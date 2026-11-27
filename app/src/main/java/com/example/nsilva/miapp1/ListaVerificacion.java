package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.eVerificacion;

import java.io.IOException;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

public class ListaVerificacion extends AppCompatActivity implements AdapterView.OnItemClickListener  {

    public ClaseGlobal G;
    public Verificacion oVerif;
    public ArrayList<Verificacion> ArrVerificacion;

    AppDatabas appDatabase;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;


    public void ValidaUsuario(){
        //Validar online en caso el usuario ya no exista eliminar todas las tablas

        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=22;
        CC.sToken="";
        CC.sCodUsu=G.sUser.trim();

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                outNegocio oNegResp;
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp=response.body();


                if (oNegResp.nExisteUsuario==0){
                    AppDatabas appDatabase;
                    appDatabase = AppDatabas.getIntance(ListaVerificacion.this);
                    appDatabase.GetUsuarioDAO().TruncateTable();
                    appDatabase.GetUsuariorolesDAO().TruncateTable();



                    ListaVerificacion.this.finish();
                    Toast.makeText(ListaVerificacion.this,"Su Usuario está deshabilitado",Toast.LENGTH_SHORT).show();
                    System.exit(0);

                }else{
                    String R;
                    R=G.ValidaUsuarioOffLine("3",ListaVerificacion.this);
                    if (R.compareTo("1")!=0){
                        ListaVerificacion.this.finish();
                        Toast.makeText(ListaVerificacion.this,R,Toast.LENGTH_SHORT).show();
                    }
                }


            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){

                    String R;
                    R=G.ValidaUsuarioOffLine("3",ListaVerificacion.this);
                    if (R.compareTo("1")!=0){
                        ListaVerificacion.this.finish();
                        Toast.makeText(ListaVerificacion.this,R,Toast.LENGTH_SHORT).show();
                    }

                    Toast.makeText(ListaVerificacion.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(ListaVerificacion.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
            }
        });


    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_verificacion);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        String sValida;

        ValidaUsuario();

        CargaPagos();

        ListView ListaData = (ListView)findViewById(R.id.lstPagos);
        ListaData.setOnItemClickListener(this);

    }

    @Override
    protected void onStart() {
        super.onStart();

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        CargaPagos();

    }

    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        Integer i;
        try{
            switch (parent.getId()){
                case R.id.lstPagos:

                    Intent intent = new Intent(this, VerificDom.class);
                    intent.putExtra("DatosGloables", G);

                    oVerif=new Verificacion();
                    oVerif=ArrVerificacion.get(position);
                    intent.putExtra("sDNI", oVerif.GetDNI());
                    intent.putExtra("sTipo", oVerif.GetVendedor().toString().trim());
                    intent.putExtra("sTarea", oVerif.GetCliente().toString().trim());

                    startActivity(intent);


                    break;



            }
        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }

    public void CargaPagos(){
        int i;

        //final String Metodo = "RecuperaVerificaciones";

        try {


            appDatabase = AppDatabas.getIntance(this);
            List<eVerificacion> ListaVerif;
            ListaVerif=appDatabase.GetVerificacionDAO().ListaVerificaciones();

            //CARGA DATA
            String sData;
            ArrVerificacion=new ArrayList<>();

            for (i=0;i<=ListaVerif.size()-1;i++){
                oVerif=new Verificacion();
                //DNI
                oVerif.SetDNI(ListaVerif.get(i).cDoc);
                //Prestamo
                oVerif.SetPrestamo(String.valueOf(ListaVerif.get(i).nPrestamo));
                //Cliente
                oVerif.SetCliente(ListaVerif.get(i).cCliente);
                //Vendedor
                oVerif.SetVendedor(ListaVerif.get(i).cCodUsuCob);
                //Verificado
                oVerif.SetVerificado("");

                ArrVerificacion.add(oVerif);

            }

            ListView ListaData = (ListView)findViewById(R.id.lstPagos);
            ListaData.setAdapter(new ClsListaVerficacion(this,ArrVerificacion));


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }


    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {

        if (keyCode == KeyEvent.KEYCODE_BACK) {

            new AlertDialog.Builder(this)
                    .setIcon(android.R.drawable.ic_dialog_alert)
                    .setTitle("Salir de Pantalla de Verifiacion")
                    .setMessage("Estás seguro?")
                    .setNegativeButton(android.R.string.cancel, null)// sin listener
                    .setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {// un listener que al pulsar, cierre la aplicacion
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            // Salir
                            ListaVerificacion.this.finish();
                        }
                    })
                    .show();

            // Si el listener devuelve true, significa que el evento esta procesado, y nadie debe hacer nada mas
            return true;
        }
        // para las demas cosas, se reenvia el evento al listener habitual
        return super.onKeyDown(keyCode, event);
    }


}
