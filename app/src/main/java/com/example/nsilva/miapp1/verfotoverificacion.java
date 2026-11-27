package com.example.nsilva.miapp1;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Base64;
import android.widget.ImageView;
import android.widget.Toast;

import com.example.nsilva.miapp1.database.AppDatabas;

import java.io.IOException;
import java.text.DateFormat;

import retrofit2.Call;
import retrofit2.Callback;

public class verfotoverificacion extends AppCompatActivity {

    public ClaseGlobal G;
    public String sDNI;
    Bitmap bitmap1;

    AppDatabas appDatabase;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_verfotoverificacion);

        Intent intent = getIntent();
        sDNI=intent.getStringExtra("DNI");

        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        RecuperaFoto();

    }

    public Bitmap StringToBitMap(String encodedString){
        try{
            byte [] encodeByte= Base64.decode(encodedString, Base64.DEFAULT);
            Bitmap bitmap= BitmapFactory.decodeByteArray(encodeByte, 0, encodeByte.length);
            return bitmap;
        }catch(Exception e){
            e.getMessage();
            return null;
        }
    }


    public void RecuperaFoto(){

        restService= new RestService();
        CC= new inNegocio();

        CC.nSolicitud=65;
        CC.sToken="";
        CC.sCodUsu=G.GetUser();
        CC.cDoc=sDNI;

        Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);

        Response.enqueue(new Callback<outNegocio>() {
            @Override
            public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                String S;
                DateFormat df;

                S=response.body().sRespuesta;
                oNegResp=response.body();

                if(oNegResp.nResultado==1){

                    String sImagen1;

                    if(oNegResp.oFotosVerificacion==null){
                        return;
                    }
                    if(oNegResp.oFotosVerificacion.size()==0){
                        return;
                    }

                    sImagen1=oNegResp.oFotosVerificacion.get(0);
                    bitmap1=StringToBitMap(sImagen1);
                    bitmap1 = Bitmap.createScaledBitmap(bitmap1, 600, 600, false);

                    ImageView iv = (ImageView)findViewById(R.id.imgfoto);
                    iv.setImageBitmap(bitmap1);

                }else{

                    AlertDialog.Builder builder = new AlertDialog.Builder(verfotoverificacion.this);
                    builder.setMessage(S)
                            .setTitle("Atención!!")
                            .setCancelable(false)
                            .setNeutralButton("Aceptar",
                                    new DialogInterface.OnClickListener() {
                                        public void onClick(DialogInterface dialog, int id) {
                                            dialog.cancel();
                                        }
                                    });
                    AlertDialog alert = builder.create();
                    alert.show();

                }

            }

            @Override
            public void onFailure(Call<outNegocio> call, Throwable t) {


                if (t instanceof IOException){

                    Toast.makeText(verfotoverificacion.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(verfotoverificacion.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                    Toast.makeText(verfotoverificacion.this,"Error en el Servidor Principal",Toast.LENGTH_SHORT).show();
                }


            }


        });

    }

}
