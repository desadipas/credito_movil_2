package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.ui.BandejaConsultaVacaciones;
import com.example.nsilva.miapp1.ui.BandejaTasacion;
import com.example.nsilva.miapp1.ui.ConsultaBono;
import com.example.nsilva.miapp1.ui.SolicitudVacaciones;
import com.example.nsilva.miapp1.ui.TasaPreferencial;
import com.example.nsilva.miapp1.ui.Tasacion;
import com.example.nsilva.miapp1.ui.bandejasolicitudes;

import java.io.IOException;
import java.text.DateFormat;

import androidx.appcompat.app.AppCompatActivity;
import retrofit2.Call;
import retrofit2.Callback;

public class menusolicitud extends AppCompatActivity {
    public ClaseGlobal G;

    AppDatabas appDatabase;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menusolicitud);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        ValidaUsuario();


    }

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
                    appDatabase = AppDatabas.getIntance(menusolicitud.this);
                    appDatabase.GetUsuarioDAO().TruncateTable();
                    appDatabase.GetUsuariorolesDAO().TruncateTable();


                    menusolicitud.this.finish();
                    Toast.makeText(menusolicitud.this,"Su Usuario está deshabilitado",Toast.LENGTH_SHORT).show();
                    System.exit(0);

                }
            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {

                if (t instanceof IOException){

                    String R;
                    /*
                    R=G.ValidaUsuarioOffLine("1",menusolicitud.this);
                    if (R.compareTo("1")!=0){
                        menusolicitud.this.finish();
                        Toast.makeText(menusolicitud.this,R,Toast.LENGTH_SHORT).show();
                    }
                     */

                    Toast.makeText(menusolicitud.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{

                    Toast.makeText(menusolicitud.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                }
            }
        });


    }

    public void LlamaAmpliaciones(View view){
        Intent intent = new Intent(this, bandejaampliaciones.class);
        intent.putExtra("DatosGloables", G);
        startActivity(intent);

    }

    public void LlamaRegistrarCrediPlus(View view) {

        Intent intent = new Intent(this, solcredpyme.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sProd", "10");
        intent.putExtra("nAmpliado", "0");

        startActivity(intent);
    }

    public void LlamaRegistrarSolicitud(View view){

        Intent intent = new Intent(this, solcredpyme.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sProd", "3");
        intent.putExtra("nAmpliado", "0");
        intent.putExtra("bDatosTemporales", true); // muestra el botón Datos Temporales y la precarga

        startActivity(intent);

        //********** SOLO PARA FRANCESCA
        /*
        Intent intent = new Intent(this, solcredpymeexcepcion.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sProd", "3");
        startActivity(intent);

         */


    }

    public void LlamaListaGrupos(View view){
        Intent intent = new Intent(this, gruposcomunales.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaRegistrarConsumo(View view){
        Intent intent = new Intent(this, SolCred.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sProd", "4");

        startActivity(intent);

    }

    public void LlamaRegistrarSemanal(View view){



        Intent intent = new Intent(this, solcredpyme.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sProd", "6");
        intent.putExtra("nAmpliado", "0");

        startActivity(intent);



        //********** SOLO PARA FRANCESCA
        /*
        Intent intent = new Intent(this, solcredpymeexcepcion.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sProd", "6");
        intent.putExtra("nAmpliado", "0");
        startActivity(intent);


         */

    }

    public void LlamaRegistrarCatorcenalPyme(View view){



        Intent intent = new Intent(this, solcredpyme.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sProd", "11");
        intent.putExtra("nAmpliado", "0");

        startActivity(intent);



        //********** SOLO PARA FRANCESCA
        /*
        Intent intent = new Intent(this, solcredpymeexcepcion.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sProd", "6");
        intent.putExtra("nAmpliado", "0");
        startActivity(intent);


         */

    }

    public void LlamaRegistrarMiQuincena(View view){



        Intent intent = new Intent(this, solcredpyme.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sProd", "12");
        intent.putExtra("nAmpliado", "0");

        startActivity(intent);



        //********** SOLO PARA FRANCESCA
        /*
        Intent intent = new Intent(this, solcredpymeexcepcion.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sProd", "6");
        intent.putExtra("nAmpliado", "0");
        startActivity(intent);


         */

    }
    public void LlamaRegistrarSemanalJunior(View view){
        Intent intent = new Intent(this, solcredpyme.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sProd", "7");
        intent.putExtra("nAmpliado", "0");

        startActivity(intent);
    }

    public void LlamaRegistrarCreditoParalelo(View view){
        Intent intent = new Intent(this, solcredpyme.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sProd", "8");
        intent.putExtra("nAmpliado", "0");

        startActivity(intent);
    }


    public void LlamaVentaInanctivos(View view){
        Intent intent = new Intent(this, offClientesinactivos.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaRegistrarEmepnio(View view){
        Intent intent = new Intent(this, solicitudempenio.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sProd", "5");

        startActivity(intent);

    }

    public void LlamaPrecalificacion(View view){
        Intent intent = new Intent(this, precalifnew.class);
        //Intent intent = new Intent(this, PreCalificacion.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sTipoPrecalif", "P");

        startActivity(intent);

    }

    public void LlamaSimulador(View view){
        Intent intent = new Intent(this, Simulador.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void Llamabandejasolenviados(View view){
        Intent intent = new Intent(this, offsolicitudesenviados.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void Llamabandejasolsalida(View view){
        Intent intent = new Intent(this, offsolicitudessalida.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaProspectoEmpenio(View view){
        Intent intent = new Intent(this, prospectoempenio.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaBonoXColocacion(View view){
        Intent intent = new Intent(this, bonopromotor.class);
        intent.putExtra("DatosGloables", G);

        startActivity(intent);

    }

    public void LlamaSolicitudExcepcion(View view){
        Intent intent = new Intent(this, solcredpymeexcepcion.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sProd", "3");

        startActivity(intent);


    }

    public void LlamaRegistrarSemanalExcepcion(View view){
        Intent intent = new Intent(this, solcredpymeexcepcion.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sProd", "6");
        intent.putExtra("nAmpliado", "0");

        startActivity(intent);
    }

    public void LlamaRegistrarSemanalPequenioExcepcion(View view){
        Intent intent = new Intent(this, solcredpymeexcepcion.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sProd", "7");
        intent.putExtra("nAmpliado", "0");

        startActivity(intent);
    }

    public void LlamaConsultaSolicitudes(View view){
        Intent intent = new Intent(this, bandejasolicitudes.class);
        intent.putExtra("DatosGlobales", G);
        startActivity(intent);
    }

    public void LlamaATasacion(View view){
        Intent intent = new Intent(this, Tasacion.class);
        intent.putExtra("DatosGlobales", G);
        startActivity(intent);



    }

    public void LlamaABandejaTasacion(View view){
        Intent intent = new Intent(this, BandejaTasacion.class);
        intent.putExtra("DatosGlobales", G);
        startActivity(intent);
    }

    public void LlamaConsultaBono(View view){
        Intent intent = new Intent(this, ConsultaBono.class);
        intent.putExtra("DatosGlobales", G);
        startActivity(intent);
    }

    public void LlamaTasaPreferencial(View view){
        Intent intent = new Intent(this, TasaPreferencial.class);
        intent.putExtra("DatosGlobales", G);
        startActivity(intent);
    }

    public void LlamaSolVaciones(View view){
        Intent intent = new Intent(this, SolicitudVacaciones.class);
        intent.putExtra("DatosGlobales", G);
        startActivity(intent);
    }

    public void LlamaConsultaVacaciones(View view){
        Intent intent = new Intent(this, BandejaConsultaVacaciones.class);
        intent.putExtra("DatosGlobales", G);
        startActivity(intent);
    }

}
