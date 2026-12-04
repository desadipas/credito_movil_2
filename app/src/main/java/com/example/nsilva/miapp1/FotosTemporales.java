package com.example.nsilva.miapp1;

import android.Manifest;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Base64;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.dFotos;
import com.example.nsilva.miapp1.entidad.eCatalogocodigos;
import com.example.nsilva.miapp1.entidad.eDatosTemporal;
import com.example.nsilva.miapp1.entidad.eDatosTemporalFotos;
import com.example.nsilva.miapp1.utils.Utilidades;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Registro temporal de fotos y coordenadas (negocio y domicilio) por documento.
 * Se guarda en las tablas DatosTemporal / DatosTemporalFotos y EvaluacionNueva lo recarga al buscar el documento.
 */
public class FotosTemporales extends AppCompatActivity {

    private static final int REQUEST_IMAGE_CAPTURE = 1;
    private static final int REQUEST_CAMERA_PERMISSION = 100;
    private static final int REQUEST_STORAGE_PERMISSION = 101;
    private static final String ALBUM_GALERIA = "DatosTemporales";

    // Foto que espera el permiso de almacenamiento (Android < 10) para descargarse
    dFotos fotoPorDescargar;
    private static final int REQUEST_OBTENER_UBICACION = 2000;
    private static final int REQUEST_OBTENER_UBICACION_DOMI = 2001;

    ClaseGlobal G;
    AppDatabas appDatabase;

    EditText txtdoctemp;
    Spinner cbotipofoto;
    RecyclerView lsfotos;
    TextView lbllatitud, lbllongitud, lbllatdomi, lbllongdomi, lblestadotemp;

    ArrayList<dFotos> ListaFotos = new ArrayList<>();
    ArrayList<String> ArrTiposFotos;

    Double Latitud, Longitud, LatitudDomi, LongitudDomi;
    Uri selectedImage;
    String mDirAbsoluto;

    // true cuando lo que se ve en pantalla ya está guardado (o cargado desde la base)
    boolean bGuardado = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fotos_temporales);

        // Se necesitan cámara y ubicación activadas
        if (!tienePermisos()) {
            Toast.makeText(this, "Debe activar los permisos de cámara y ubicación para usar Datos Temporales", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        G = (ClaseGlobal) getIntent().getExtras().getSerializable("DatosGloables");
        appDatabase = AppDatabas.getIntance(this);

        txtdoctemp = (EditText) findViewById(R.id.txtdoctemp);
        cbotipofoto = (Spinner) findViewById(R.id.cbotipofoto);
        lsfotos = (RecyclerView) findViewById(R.id.lsfotos);
        lbllatitud = (TextView) findViewById(R.id.lbllatitud);
        lbllongitud = (TextView) findViewById(R.id.lbllongitud);
        lbllatdomi = (TextView) findViewById(R.id.lbllatdomi);
        lbllongdomi = (TextView) findViewById(R.id.lbllongdomi);
        lblestadotemp = (TextView) findViewById(R.id.lblestadotemp);

        lsfotos.setLayoutManager(new LinearLayoutManager(this));

        CargaTiposDeFotos();
        RefrescaFotos();
    }

    private boolean tienePermisos() {
        return ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
                && ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED;
    }

    // Mismo catálogo (1034) y formato que EvaluacionNueva.CargaTiposDeFotos
    private void CargaTiposDeFotos() {
        List<eCatalogocodigos> Cat = appDatabase.GetCatalogocodigosDAO().ListaValoresCodigo(1034, "1034");
        ArrTiposFotos = new ArrayList<>();
        for (int i = 0; i <= Cat.size() - 1; i++) {
            ArrTiposFotos.add(String.format("%1$-100s", Cat.get(i).cDescripcion) + Cat.get(i).cValor);
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this,
                android.R.layout.simple_spinner_dropdown_item, ArrTiposFotos);
        cbotipofoto.setAdapter(adapter);
    }

    // Vuelve a pintar la lista; si se borra una foto desde la lista, hay cambios sin guardar
    private void RefrescaFotos() {
        clsAdapterListaFotos adapter = new clsAdapterListaFotos(ListaFotos, new clsAdapterListaFotos.OnDescargarListener() {
            @Override
            public void onDescargar(dFotos foto) {
                ConfirmaDescarga(foto);
            }
        });
        adapter.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() {
            @Override
            public void onItemRangeRemoved(int positionStart, int itemCount) {
                bGuardado = false;
            }
        });
        lsfotos.setAdapter(adapter);
    }

    private void PintaCoordenadas() {
        lbllatitud.setText(Latitud == null ? "" : String.valueOf(Latitud));
        lbllongitud.setText(Longitud == null ? "" : String.valueOf(Longitud));
        lbllatdomi.setText(LatitudDomi == null ? "" : String.valueOf(LatitudDomi));
        lbllongdomi.setText(LongitudDomi == null ? "" : String.valueOf(LongitudDomi));
    }

    private boolean hayCoordenadas() {
        return (Latitud != null && Latitud != 0.0) || (Longitud != null && Longitud != 0.0)
                || (LatitudDomi != null && LatitudDomi != 0.0) || (LongitudDomi != null && LongitudDomi != 0.0);
    }

    private boolean hayContenido() {
        return ListaFotos.size() > 0 || hayCoordenadas();
    }

    private void muestraAviso(String mensaje) {
        new AlertDialog.Builder(this)
                .setMessage(mensaje)
                .setTitle("Atención!!")
                .setCancelable(false)
                .setNeutralButton("Aceptar", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        dialog.cancel();
                    }
                }).show();
    }

    private boolean documentoValido() {
        if (txtdoctemp.getText().toString().trim().length() != 8) {
            muestraAviso("Numero de Documento debe ser de 8 digitos");
            txtdoctemp.requestFocus();
            return false;
        }
        return true;
    }

    // ---------------------------------------------------------------- Búsqueda / limpieza

    public void BuscarDocumento(View view) {
        if (!documentoValido()) return;

        if (hayContenido() && !bGuardado) {
            new AlertDialog.Builder(this)
                    .setTitle("Atención!!")
                    .setMessage("Hay cambios sin guardar. ¿Desea reemplazarlos con lo registrado para este documento?")
                    .setPositiveButton("Si", new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int id) {
                            CargaDocumento();
                        }
                    })
                    .setNegativeButton("No", null)
                    .show();
        } else {
            CargaDocumento();
        }
    }

    private void CargaDocumento() {
        String cDoc = txtdoctemp.getText().toString().trim();

        List<eDatosTemporal> D = appDatabase.GetDatosTemporalDAO().GetPorDoc(cDoc);
        List<eDatosTemporalFotos> FT = appDatabase.GetDatosTemporalFotosDAO().ListaFotos(cDoc);

        ListaFotos = new ArrayList<>();
        Latitud = Longitud = LatitudDomi = LongitudDomi = null;

        if (D.size() == 0 && FT.size() == 0) {
            RefrescaFotos();
            PintaCoordenadas();
            bGuardado = true;
            lblestadotemp.setText("");
            Toast.makeText(this, "No hay datos temporales para este documento", Toast.LENGTH_LONG).show();
            return;
        }

        if (D.size() > 0) {
            Latitud = D.get(0).nLatitud;
            Longitud = D.get(0).nLongitud;
            LatitudDomi = D.get(0).nLatitudDomi;
            LongitudDomi = D.get(0).nLongitudDomi;
        }

        for (int i = 0; i <= FT.size() - 1; i++) {
            try {
                dFotos F = new dFotos();
                F.iFoto = Utilidades.miniatura(Utilidades.StringToBitMap(FT.get(i).nImagen), 160);
                F.cCodTipo = FT.get(i).cCodTipo;
                F.cTipo = FT.get(i).cNomTipo;
                F.uploadBuffer = FT.get(i).nImagen;
                F.cRutaFoto = FT.get(i).cRutaImagen;
                ListaFotos.add(F);
            } catch (Exception e) {
                // foto ilegible: se omite
            }
        }

        RefrescaFotos();
        PintaCoordenadas();
        bGuardado = true;
        lblestadotemp.setText("Registro cargado, puede seguir editando");
    }

    public void LimpiarPantalla(View view) {
        if (hayContenido() && !bGuardado) {
            new AlertDialog.Builder(this)
                    .setTitle("Atención!!")
                    .setMessage("Hay cambios sin guardar. ¿Desea limpiar la pantalla?")
                    .setPositiveButton("Si", new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int id) {
                            Limpia();
                        }
                    })
                    .setNegativeButton("No", null)
                    .show();
        } else {
            Limpia();
        }
    }

    private void Limpia() {
        txtdoctemp.setText("");
        ListaFotos = new ArrayList<>();
        Latitud = Longitud = LatitudDomi = LongitudDomi = null;
        RefrescaFotos();
        PintaCoordenadas();
        lblestadotemp.setText("");
        bGuardado = true;
    }

    // ---------------------------------------------------------------- Fotos

    public void TomarFoto(View view) {
        if (cbotipofoto.getSelectedItem() == null) {
            Toast.makeText(this, "Debe Seleccionar un tipo de foto", Toast.LENGTH_SHORT).show();
            return;
        }
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA_PERMISSION);
            return;
        }
        abrirCamara();
    }

    // Guarda la foto como <fecha-hora>.jpg en getExternalFilesDir
    private void abrirCamara() {
        try {
            Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            String cFecha = new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss", Locale.getDefault()).format(new Date());
            File file = new File(getExternalFilesDir(null), cFecha + ".jpg");
            selectedImage = FileProvider.getUriForFile(getApplicationContext(), getPackageName() + ".provider", file);
            mDirAbsoluto = file.getAbsolutePath();
            takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, selectedImage);
            takePictureIntent.addFlags(Intent.FLAG_GRANT_WRITE_URI_PERMISSION | Intent.FLAG_GRANT_READ_URI_PERMISSION);
            // No usar resolveActivity(): en Android 11+ devuelve null sin <queries>
            startActivityForResult(takePictureIntent, REQUEST_IMAGE_CAPTURE);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "No hay app de cámara", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "No se pudo abrir la cámara: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_CAMERA_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                abrirCamara();
            } else {
                Toast.makeText(this, "Se necesita el permiso de cámara para tomar fotos", Toast.LENGTH_LONG).show();
            }
        } else if (requestCode == REQUEST_STORAGE_PERMISSION) {
            dFotos F = fotoPorDescargar;
            fotoPorDescargar = null;
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                if (F != null) DescargaFotoGaleria(F);
            } else {
                Toast.makeText(this, "Se necesita el permiso de almacenamiento para descargar la foto", Toast.LENGTH_LONG).show();
            }
        }
    }

    // ---------------------------------------------------------------- Descargar foto a la galería

    private void ConfirmaDescarga(final dFotos F) {
        String cTipo = F.cTipo == null ? "" : F.cTipo.trim();
        new AlertDialog.Builder(this)
                .setTitle("Descargar foto")
                .setMessage("¿Desea descargar la foto" + (cTipo.isEmpty() ? "" : " '" + cTipo + "'") + " a la galería del celular?")
                .setPositiveButton("Si", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        DescargaFotoGaleria(F);
                    }
                })
                .setNegativeButton("No", null)
                .show();
    }

    private void DescargaFotoGaleria(dFotos F) {
        // Android < 10 necesita permiso de escritura en el almacenamiento público
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q
                && ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE)
                != PackageManager.PERMISSION_GRANTED) {
            fotoPorDescargar = F;
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, REQUEST_STORAGE_PERMISSION);
            return;
        }

        try {
            // Preferir el archivo original (resolución completa con sello de fecha); si no existe, el Base64 guardado
            Bitmap bmp = null;
            if (F.cRutaFoto != null && new File(F.cRutaFoto).exists()) {
                bmp = BitmapFactory.decodeFile(F.cRutaFoto);
            }
            if (bmp == null && F.uploadBuffer != null) {
                bmp = Utilidades.StringToBitMap(F.uploadBuffer);
            }
            if (bmp == null) {
                muestraAviso("No se pudo leer la foto");
                return;
            }

            String cDoc = txtdoctemp.getText().toString().trim();
            String cTipo = F.cTipo == null ? "" : F.cTipo.trim().replaceAll("[^A-Za-z0-9]+", "_");
            String cNombre = "Temporal_" + (cDoc.isEmpty() ? "" : cDoc + "_") + (cTipo.isEmpty() ? "" : cTipo + "_")
                    + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date()) + ".jpg";

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                ContentResolver resolver = getContentResolver();
                ContentValues values = new ContentValues();
                values.put(MediaStore.Images.Media.DISPLAY_NAME, cNombre);
                values.put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg");
                values.put(MediaStore.Images.Media.RELATIVE_PATH, Environment.DIRECTORY_PICTURES + "/" + ALBUM_GALERIA);
                values.put(MediaStore.Images.Media.IS_PENDING, 1);
                Uri uri = resolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);
                if (uri == null) throw new Exception("No se pudo crear el archivo en la galería");
                OutputStream os = resolver.openOutputStream(uri);
                if (os == null) throw new Exception("No se pudo escribir en la galería");
                try {
                    bmp.compress(Bitmap.CompressFormat.JPEG, 95, os);
                } finally {
                    os.close();
                }
                values.clear();
                values.put(MediaStore.Images.Media.IS_PENDING, 0);
                resolver.update(uri, values, null, null);
            } else {
                File dir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), ALBUM_GALERIA);
                if (!dir.exists() && !dir.mkdirs()) throw new Exception("No se pudo crear la carpeta " + dir.getAbsolutePath());
                File file = new File(dir, cNombre);
                FileOutputStream fos = new FileOutputStream(file);
                try {
                    bmp.compress(Bitmap.CompressFormat.JPEG, 95, fos);
                } finally {
                    fos.close();
                }
                MediaScannerConnection.scanFile(this, new String[]{file.getAbsolutePath()}, new String[]{"image/jpeg"}, null);
            }

            Toast.makeText(this, "Foto descargada en Galería > Pictures/" + ALBUM_GALERIA, Toast.LENGTH_LONG).show();
        } catch (Exception e) {
            muestraAviso("No se pudo descargar la foto: " + e.getMessage());
        }
    }

    // ---------------------------------------------------------------- Eliminar temporales

    public void EliminarTemporales(View view) {
        new AlertDialog.Builder(this)
                .setTitle("Atención!!")
                .setMessage("Se eliminarán TODOS los datos temporales (fotos y coordenadas) de todos los documentos. ¿Desea continuar?")
                .setPositiveButton("Si", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        try {
                            appDatabase.runInTransaction(new Runnable() {
                                @Override
                                public void run() {
                                    appDatabase.GetDatosTemporalFotosDAO().TruncateTable();
                                    appDatabase.GetDatosTemporalDAO().TruncateTable();
                                }
                            });
                        } catch (Exception e) {
                            muestraAviso("No se pudo eliminar: " + e.getMessage());
                            return;
                        }
                        Limpia();
                        Toast.makeText(FotosTemporales.this, "Datos temporales eliminados", Toast.LENGTH_LONG).show();
                    }
                })
                .setNegativeButton("No", null)
                .show();
    }

    private void ProcesaFotoCapturada() throws Exception {
        // Foto a resolución completa con la orientación corregida y el sello de fecha y hora
        Bitmap bmp = Utilidades.escalarBitmap(mDirAbsoluto, 1);
        if (bmp == null) {
            Toast.makeText(this, "No se pudo leer la foto", Toast.LENGTH_SHORT).show();
            return;
        }
        bmp = Utilidades.estamparFechaHora(bmp);
        try {
            FileOutputStream fos = new FileOutputStream(mDirAbsoluto);
            bmp.compress(Bitmap.CompressFormat.JPEG, 90, fos);
            fos.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        // Lado mayor = 1200 px, JPEG 85 y Base64 (igual que EvaluacionNueva)
        int ladoMax = 1200;
        float escala = Math.min(1f, (float) ladoMax / Math.max(bmp.getWidth(), bmp.getHeight()));
        Bitmap reducido = Bitmap.createScaledBitmap(bmp,
                Math.round(bmp.getWidth() * escala),
                Math.round(bmp.getHeight() * escala), true);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        reducido.compress(Bitmap.CompressFormat.JPEG, 85, baos);
        String uploadBuffer = Base64.encodeToString(baos.toByteArray(), Base64.NO_WRAP);

        String cSel = cbotipofoto.getSelectedItem().toString();
        dFotos F = new dFotos();
        F.iFoto = Utilidades.miniatura(reducido, 160);
        F.cTipo = cSel.substring(0, cSel.length() - 15).trim();
        F.cCodTipo = cSel.substring(cSel.length() - 15).trim();
        F.uploadBuffer = uploadBuffer;
        F.cRutaFoto = mDirAbsoluto;
        ListaFotos.add(F);

        RefrescaFotos();
        bGuardado = false;
    }

    // ---------------------------------------------------------------- Geolocalización

    public void GrabaDatosGeo(View view) {
        Intent intent = new Intent(getApplication(), ubicaciongps.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("ncodcred", 0);
        intent.putExtra("nTipoVerificacion", 0);
        intent.putExtra("Longitud", Longitud);
        intent.putExtra("Latitud", Latitud);
        startActivityForResult(intent, REQUEST_OBTENER_UBICACION);
    }

    public void GrabaDatosGeoDomi(View view) {
        Intent intent = new Intent(getApplication(), ubicaciongps.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("ncodcred", 0);
        intent.putExtra("nTipoVerificacion", 0);
        intent.putExtra("cTextoBoton", "Registrar Ubicación de Domicilio");
        intent.putExtra("Longitud", LongitudDomi);
        intent.putExtra("Latitud", LatitudDomi);
        startActivityForResult(intent, REQUEST_OBTENER_UBICACION_DOMI);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != RESULT_OK) return;
        try {
            if (requestCode == REQUEST_IMAGE_CAPTURE) {
                ProcesaFotoCapturada();
            } else if (requestCode == REQUEST_OBTENER_UBICACION) {
                Longitud = data.getDoubleExtra("Longitud", 0);
                Latitud = data.getDoubleExtra("Latitud", 0);
                PintaCoordenadas();
                bGuardado = false;
            } else if (requestCode == REQUEST_OBTENER_UBICACION_DOMI) {
                LongitudDomi = data.getDoubleExtra("Longitud", 0);
                LatitudDomi = data.getDoubleExtra("Latitud", 0);
                PintaCoordenadas();
                bGuardado = false;
            }
        } catch (Exception e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    // ---------------------------------------------------------------- Aceptar (guardar)

    public void Aceptar(View view) {
        if (!documentoValido()) return;

        if (ListaFotos.size() == 0 && !hayCoordenadas()) {
            muestraAviso("Debe registrar como minimo 1 foto o las coordenadas del negocio o del domicilio");
            return;
        }

        final String cDoc = txtdoctemp.getText().toString().trim();
        final Date FHoy = new Date();

        try {
            // Reemplaza el registro anterior de ese documento
            appDatabase.runInTransaction(new Runnable() {
                @Override
                public void run() {
                    appDatabase.GetDatosTemporalDAO().DeleteDocumento(cDoc);
                    appDatabase.GetDatosTemporalFotosDAO().DeleteDocumento(cDoc);

                    eDatosTemporal T = new eDatosTemporal();
                    T.cDoc = cDoc;
                    T.nLatitud = Latitud == null ? 0.0 : Latitud;
                    T.nLongitud = Longitud == null ? 0.0 : Longitud;
                    T.nLatitudDomi = LatitudDomi == null ? 0.0 : LatitudDomi;
                    T.nLongitudDomi = LongitudDomi == null ? 0.0 : LongitudDomi;
                    T.dFechareg = FHoy;
                    T.cUser = G == null ? "" : G.GetUser();
                    appDatabase.GetDatosTemporalDAO().insert(T);

                    for (int i = 0; i <= ListaFotos.size() - 1; i++) {
                        eDatosTemporalFotos F = new eDatosTemporalFotos();
                        F.cDoc = cDoc;
                        F.cCodTipo = ListaFotos.get(i).cCodTipo;
                        F.cNomTipo = ListaFotos.get(i).cTipo;
                        F.nImagen = ListaFotos.get(i).uploadBuffer;
                        F.cRutaImagen = ListaFotos.get(i).cRutaFoto;
                        F.dFechareg = FHoy;
                        appDatabase.GetDatosTemporalFotosDAO().insert(F);
                    }
                }
            });
        } catch (Exception e) {
            muestraAviso("No se pudo guardar: " + e.getMessage());
            return;
        }

        bGuardado = true;
        Toast.makeText(this, "Datos temporales guardados", Toast.LENGTH_LONG).show();
        finish();
    }

    @Override
    public void onBackPressed() {
        if (hayContenido() && !bGuardado) {
            new AlertDialog.Builder(this)
                    .setTitle("Atención!!")
                    .setMessage("Hay cambios sin guardar. ¿Desea salir sin guardar?")
                    .setPositiveButton("Si", new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int id) {
                            finish();
                        }
                    })
                    .setNegativeButton("No", null)
                    .show();
        } else {
            super.onBackPressed();
        }
    }
}
