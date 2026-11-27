package com.example.nsilva.miapp1.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Patterns;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import com.example.nsilva.miapp1.R;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;

import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class Utilidades {

    // Decodifica un archivo de imagen (inSampleSize = factor) y corrige la orientación EXIF
    public static Bitmap escalarBitmap(String ruta, int factor) {
        BitmapFactory.Options opciones = new BitmapFactory.Options();
        opciones.inJustDecodeBounds = false;
        opciones.inSampleSize = factor;
        Bitmap bitmap = BitmapFactory.decodeFile(ruta, opciones);
        if (bitmap == null) return null;
        try {
            ExifInterface exif = new ExifInterface(ruta);
            int orientacion = exif.getAttributeInt(ExifInterface.TAG_ORIENTATION, 1);
            Matrix matrix = new Matrix();
            if (orientacion == 6) {
                matrix.postRotate(90);
            } else if (orientacion == 3) {
                matrix.postRotate(180);
            } else if (orientacion == 8) {
                matrix.postRotate(270);
            } else {
                return bitmap;
            }
            return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        } catch (Exception e) {
            return bitmap;
        }
    }

    // Miniatura con el lado mayor = ladoMax (para las listas)
    public static Bitmap miniatura(Bitmap origen, int ladoMax) {
        if (origen == null) return null;
        float escala = Math.min(1f, (float) ladoMax / Math.max(origen.getWidth(), origen.getHeight()));
        return Bitmap.createScaledBitmap(origen, Math.max(1, Math.round(origen.getWidth() * escala)),
                Math.max(1, Math.round(origen.getHeight() * escala)), true);
    }

    // Dibuja la fecha y hora actual en la esquina inferior derecha de la foto
    public static Bitmap estamparFechaHora(Bitmap origen) {
        Bitmap bmp = origen.isMutable() ? origen : origen.copy(Bitmap.Config.ARGB_8888, true);
        if (bmp == null) return origen;
        if (bmp != origen) origen.recycle();

        String texto = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault()).format(new Date());
        float ladoMayor = Math.max(bmp.getWidth(), bmp.getHeight());
        float margen = ladoMayor * 0.015f;

        Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        paint.setColor(Color.WHITE);
        paint.setTypeface(Typeface.DEFAULT_BOLD);
        paint.setTextSize(ladoMayor * 0.03f);

        Rect r = new Rect();
        paint.getTextBounds(texto, 0, texto.length(), r);

        float derecha = bmp.getWidth() - margen;
        float abajo = bmp.getHeight() - margen;
        float x = derecha - r.width();
        float y = abajo - (r.height() * 0.25f); // deja espacio al descendente

        Paint fondo = new Paint();
        fondo.setColor(Color.argb(140, 0, 0, 0));
        float pad = margen * 0.5f;

        Canvas canvas = new Canvas(bmp);
        canvas.drawRect(x - pad, y - r.height() - pad, derecha + pad, abajo + pad * 0.5f, fondo);
        canvas.drawText(texto, x - r.left, y, paint);
        return bmp;
    }

    public static Bitmap StringToBitMap(String encodedString){
        try{
            byte [] encodeByte= Base64.decode(encodedString, Base64.DEFAULT);
            Bitmap bitmap= BitmapFactory.decodeByteArray(encodeByte, 0, encodeByte.length);
            return bitmap;
        }catch(Exception e){
            e.getMessage();
            return null;
        }
    }

    public static void cargarImagen(final Context context, ImageView img, String uri, final String errorMessage) {
        try {
            Picasso.with(context)
                    .load(uri)
                    .error(R.drawable.ic_menu_send)
                    .skipMemoryCache()
                    .fit()
                    .centerInside()
                    .into(img, new Callback() {
                @Override
                public void onSuccess() {
                }
                @Override
                public void onError() {
                    Toast.makeText(context, errorMessage, Toast.LENGTH_SHORT).show();
                }
            });
        } catch (Exception ex) {
        }
    }

    public static Uri getImageUri(Context inContext, Bitmap inImage) {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        inImage.compress(Bitmap.CompressFormat.JPEG, 100, bytes);
        String path = MediaStore.Images.Media.insertImage(inContext.getContentResolver(), inImage, "Title", null);
        return Uri.parse(path);
    }

    public static void cargarImagenBitmap(final Context context, final ImageView img, String uri, final String errorMessage) {
        try {
            Drawable mDrawable = new BitmapDrawable(  context.getResources(),  StringToBitMap(uri) );
            Picasso.with(context)
                    .load( R.drawable.ic_menu_camera )
                    .error(R.drawable.ic_menu_send)
                    .skipMemoryCache()
                    .centerInside()
                    .into(img);
        } catch (Exception ex) {
        }
    }

    public static <T> void setSpinnerArrayAdapter(Spinner sp, List<T> itemList) {
        ArrayAdapter<T> municipio_adapter = new ArrayAdapter<T>(sp.getContext(), android.R.layout.simple_spinner_item, itemList);
        municipio_adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        sp.setAdapter(municipio_adapter);
        sp.setSelection(0);
    }

    public static Bitmap getThumbnail(Uri uri, int pnTamanio, final Context context) throws FileNotFoundException, IOException {
        InputStream input = context.getContentResolver().openInputStream(uri);
        BitmapFactory.Options onlyBoundsOptions = new BitmapFactory.Options();
        onlyBoundsOptions.inJustDecodeBounds = true;
        onlyBoundsOptions.inDither=true;//optional
        onlyBoundsOptions.inPreferredConfig=Bitmap.Config.ARGB_8888;//optional
        BitmapFactory.decodeStream(input, null, onlyBoundsOptions);
        input.close();
        if ((onlyBoundsOptions.outWidth == -1) || (onlyBoundsOptions.outHeight == -1)) {
            return null;
        }
        int originalSize = (onlyBoundsOptions.outHeight > onlyBoundsOptions.outWidth) ? onlyBoundsOptions.outHeight : onlyBoundsOptions.outWidth;
        double ratio = (originalSize > pnTamanio) ? (originalSize / pnTamanio) : 1.0;
        BitmapFactory.Options bitmapOptions = new BitmapFactory.Options();
        bitmapOptions.inSampleSize = getPowerOfTwoForSampleRatio(ratio);
        bitmapOptions.inDither = true; //optional
        bitmapOptions.inPreferredConfig=Bitmap.Config.ARGB_8888;//
        input = context.getContentResolver().openInputStream(uri);
        Bitmap bitmap = BitmapFactory.decodeStream(input, null, bitmapOptions);
        input.close();
        return bitmap;
    }

    private static int getPowerOfTwoForSampleRatio(double ratio){
        int k = Integer.highestOneBit((int)Math.floor(ratio));
        if(k==0) return 1;
        else return k;
    }

    public static boolean validarFormatoEmail( String email ) {
        return  !( email == null || TextUtils.isEmpty( email ) ) && Patterns.EMAIL_ADDRESS.matcher( email ).matches();
    }

}
