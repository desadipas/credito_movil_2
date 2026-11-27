package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Base64;
import android.view.View;
import android.widget.Button;
import android.widget.ImageSwitcher;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.io.IOException;
import java.text.DateFormat;

import retrofit2.Call;
import retrofit2.Callback;

public class VerFotos extends AppCompatActivity {

    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;

    private ProgressDialog pd = null;
    private ImageSwitcher sw;
    private Button pr,nx;
    public ClaseGlobal G;

    Bitmap bitmap1;
    Bitmap bitmap2;
    Bitmap bitmap3;
    Bitmap bitmap4;
    Bitmap bitmap5;
    Bitmap bitmap6;
    Bitmap bitmap7;
    Bitmap bitmap8;
    Bitmap bitmap9;
    Bitmap bitmap10;
    Bitmap bitmap11;
    Bitmap bitmap12;
    Bitmap bitmap13;
    Bitmap bitmap14;
    Bitmap bitmap15;
    String sCodAge;
    String sCodCred;
    int nCursor;
    ImageView iv;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ver_fotos);

        nCursor=1;

        Intent intent = getIntent();
        sCodAge=intent.getStringExtra("nCodAge");
        sCodCred=intent.getStringExtra("nCodCred");

        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");

        bitmap1=null;
        bitmap2=null;
        bitmap3=null;
        bitmap4=null;
        bitmap5=null;
        bitmap6=null;
        bitmap7=null;
        bitmap8=null;
        bitmap9=null;
        bitmap10=null;
        bitmap11=null;
        bitmap12=null;
        bitmap13=null;
        bitmap14=null;
        bitmap15=null;

        RecuperaFoto();

        pr=(Button) findViewById(R.id.cmdprev);
        nx=(Button) findViewById(R.id.cmdNext);

        iv = (ImageView)findViewById(R.id.imageView8);
        iv.setImageBitmap(bitmap1);

        pr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (nCursor>1){
                    nCursor=nCursor-1;

                }

                TextView lbldata = (TextView)findViewById(R.id.lblPag);
                lbldata.setText(String.valueOf(nCursor) + "/15");

                if (nCursor==1){
                    iv = (ImageView)findViewById(R.id.imageView8);
                    iv.setImageBitmap(bitmap1);
                    return;
                }
                if (nCursor==2){
                    iv = (ImageView)findViewById(R.id.imageView8);
                    iv.setImageBitmap(bitmap2);
                    return;
                }
                if (nCursor==3){
                    iv = (ImageView)findViewById(R.id.imageView8);
                    iv.setImageBitmap(bitmap3);
                    return;
                }
                if (nCursor==4){
                    iv = (ImageView)findViewById(R.id.imageView8);
                    iv.setImageBitmap(bitmap4);
                    return;
                }
                if (nCursor==5){
                    iv = (ImageView)findViewById(R.id.imageView8);
                    iv.setImageBitmap(bitmap5);
                    return;
                }
                if (nCursor==6){
                    iv = (ImageView)findViewById(R.id.imageView8);
                    iv.setImageBitmap(bitmap6);
                    return;
                }
                if (nCursor==7){
                    iv = (ImageView)findViewById(R.id.imageView8);
                    iv.setImageBitmap(bitmap7);
                    return;
                }
                if (nCursor==8){
                    iv = (ImageView)findViewById(R.id.imageView8);
                    iv.setImageBitmap(bitmap8);
                    return;
                }
                if (nCursor==9){
                    iv = (ImageView)findViewById(R.id.imageView8);
                    iv.setImageBitmap(bitmap9);
                    return;
                }
                if (nCursor==10){
                    iv = (ImageView)findViewById(R.id.imageView8);
                    iv.setImageBitmap(bitmap10);
                    return;
                }
                if (nCursor==11){
                    iv = (ImageView)findViewById(R.id.imageView8);
                    iv.setImageBitmap(bitmap11);
                    return;
                }
                if (nCursor==12){
                    iv = (ImageView)findViewById(R.id.imageView8);
                    iv.setImageBitmap(bitmap12);
                    return;
                }
                if (nCursor==13){
                    iv = (ImageView)findViewById(R.id.imageView8);
                    iv.setImageBitmap(bitmap13);
                    return;
                }
                if (nCursor==14){
                    iv = (ImageView)findViewById(R.id.imageView8);
                    iv.setImageBitmap(bitmap14);
                    return;
                }
                if (nCursor==15){
                    iv = (ImageView)findViewById(R.id.imageView8);
                    iv.setImageBitmap(bitmap15);
                    return;
                }

            }
        });

        nx.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (nCursor<15){
                    nCursor=nCursor+1;
                }

                TextView lbldata = (TextView)findViewById(R.id.lblPag);
                lbldata.setText(String.valueOf(nCursor) + "/15");

                if (nCursor==1){
                    iv = (ImageView)findViewById(R.id.imageView8);
                    iv.setImageBitmap(bitmap1);
                    return;
                }
                if (nCursor==2){
                    iv = (ImageView)findViewById(R.id.imageView8);
                    iv.setImageBitmap(bitmap2);
                    return;
                }
                if (nCursor==3){
                    iv = (ImageView)findViewById(R.id.imageView8);
                    iv.setImageBitmap(bitmap3);
                    return;
                }
                if (nCursor==4){
                    iv = (ImageView)findViewById(R.id.imageView8);
                    iv.setImageBitmap(bitmap4);
                    return;
                }
                if (nCursor==5){
                    iv = (ImageView)findViewById(R.id.imageView8);
                    iv.setImageBitmap(bitmap5);
                    return;
                }
                if (nCursor==6){
                    iv = (ImageView)findViewById(R.id.imageView8);
                    iv.setImageBitmap(bitmap6);
                    return;
                }
                if (nCursor==7){
                    iv = (ImageView)findViewById(R.id.imageView8);
                    iv.setImageBitmap(bitmap7);
                    return;
                }
                if (nCursor==8){
                    iv = (ImageView)findViewById(R.id.imageView8);
                    iv.setImageBitmap(bitmap8);
                    return;
                }
                if (nCursor==9){
                    iv = (ImageView)findViewById(R.id.imageView8);
                    iv.setImageBitmap(bitmap9);
                    return;
                }
                if (nCursor==10){
                    iv = (ImageView)findViewById(R.id.imageView8);
                    iv.setImageBitmap(bitmap10);
                    return;
                }
                if (nCursor==11){
                    iv = (ImageView)findViewById(R.id.imageView8);
                    iv.setImageBitmap(bitmap11);
                    return;
                }
                if (nCursor==12){
                    iv = (ImageView)findViewById(R.id.imageView8);
                    iv.setImageBitmap(bitmap12);
                    return;
                }
                if (nCursor==13){
                    iv = (ImageView)findViewById(R.id.imageView8);
                    iv.setImageBitmap(bitmap13);
                    return;
                }
                if (nCursor==14){
                    iv = (ImageView)findViewById(R.id.imageView8);
                    iv.setImageBitmap(bitmap14);
                    return;
                }
                if (nCursor==15){
                    iv = (ImageView)findViewById(R.id.imageView8);
                    iv.setImageBitmap(bitmap15);
                    return;
                }

            }
        });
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

        try {

            this.pd = ProgressDialog.show(this, "Procesando", "Espere unos segundos...", true, false);

                restService= new RestService();
                CC= new inNegocio();

                CC.nSolicitud=23;
                CC.sToken="";
                CC.sCodUsu=G.sUser.trim();
                CC.nCodcred=Integer.valueOf(sCodCred);

                Call<outNegocio> Response=restService.getServiceNegocio().PostNegocio(CC);
                Response.enqueue(new Callback<outNegocio>() {
                    @Override
                    public void onResponse(Call<outNegocio> call, retrofit2.Response<outNegocio> response) {
                        String S;
                        DateFormat df;

                        S=response.body().sRespuesta;
                        oNegResp=response.body();


                        int i;
                        for (i=0;i<=oNegResp.oFotosCredito.size()-1;i++){

                            switch (i){
                                case 0:
                                    bitmap1=StringToBitMap(oNegResp.oFotosCredito.get(i).nFoto);
                                    bitmap1 = Bitmap.createScaledBitmap(bitmap1, 1280, 1280, false);
                                    break;
                                case 1:
                                    bitmap2=StringToBitMap(oNegResp.oFotosCredito.get(i).nFoto);
                                    bitmap2 = Bitmap.createScaledBitmap(bitmap2, 1280, 1280, false);
                                    break;
                                case 2:
                                    bitmap3=StringToBitMap(oNegResp.oFotosCredito.get(i).nFoto);
                                    bitmap3 = Bitmap.createScaledBitmap(bitmap3, 1280, 1280, false);
                                    break;
                                case 3:
                                    bitmap4=StringToBitMap(oNegResp.oFotosCredito.get(i).nFoto);
                                    bitmap4 = Bitmap.createScaledBitmap(bitmap4, 1280, 1280, false);
                                    break;
                                case 4:
                                    bitmap5=StringToBitMap(oNegResp.oFotosCredito.get(i).nFoto);
                                    bitmap5 = Bitmap.createScaledBitmap(bitmap5, 1280, 1280, false);
                                    break;
                                case 5:
                                    bitmap6=StringToBitMap(oNegResp.oFotosCredito.get(i).nFoto);
                                    bitmap6 = Bitmap.createScaledBitmap(bitmap6, 1280, 1280, false);
                                    break;
                                case 6:
                                    bitmap7=StringToBitMap(oNegResp.oFotosCredito.get(i).nFoto);
                                    bitmap7 = Bitmap.createScaledBitmap(bitmap7, 1280, 1280, false);
                                    break;
                                case 7:
                                    bitmap8=StringToBitMap(oNegResp.oFotosCredito.get(i).nFoto);
                                    bitmap8 = Bitmap.createScaledBitmap(bitmap8, 1280, 1280, false);
                                    break;
                                case 8:
                                    bitmap9=StringToBitMap(oNegResp.oFotosCredito.get(i).nFoto);
                                    bitmap9 = Bitmap.createScaledBitmap(bitmap9, 1280, 1280, false);
                                    break;
                                case 9:
                                    bitmap10=StringToBitMap(oNegResp.oFotosCredito.get(i).nFoto);
                                    bitmap10 = Bitmap.createScaledBitmap(bitmap10, 1280, 1280, false);
                                    break;
                                case 10:
                                    bitmap11=StringToBitMap(oNegResp.oFotosCredito.get(i).nFoto);
                                    bitmap11 = Bitmap.createScaledBitmap(bitmap11, 1280, 1280, false);
                                    break;
                                case 11:
                                    bitmap12=StringToBitMap(oNegResp.oFotosCredito.get(i).nFoto);
                                    bitmap12 = Bitmap.createScaledBitmap(bitmap12, 1280, 1280, false);
                                    break;
                                case 12:
                                    bitmap13=StringToBitMap(oNegResp.oFotosCredito.get(i).nFoto);
                                    bitmap13 = Bitmap.createScaledBitmap(bitmap13, 1280, 1280, false);
                                    break;
                                case 13:
                                    bitmap14=StringToBitMap(oNegResp.oFotosCredito.get(i).nFoto);
                                    bitmap14 = Bitmap.createScaledBitmap(bitmap14, 1280, 1280, false);
                                    break;
                                case 14:
                                    bitmap15=StringToBitMap(oNegResp.oFotosCredito.get(i).nFoto);
                                    bitmap15 = Bitmap.createScaledBitmap(bitmap15, 1280, 1280, false);
                                    break;
                            }

                        }

                        if (oNegResp.oFotosCredito.size()>0) {
                            iv = (ImageView) findViewById(R.id.imageView8);
                            iv.setImageBitmap(bitmap1);
                        }

                        if (VerFotos.this.pd != null) {
                            VerFotos.this.pd.dismiss();
                        }


                    }

                    @Override
                    public void onFailure(Call<outNegocio> call, Throwable t) {

                        if (t instanceof IOException){
                            if (VerFotos.this.pd != null) {
                                VerFotos.this.pd.dismiss();
                            }
                            Toast.makeText(VerFotos.this,"No hay conexion a Internet",Toast.LENGTH_SHORT).show();
                        }
                        else{
                            if (VerFotos.this.pd != null) {
                                VerFotos.this.pd.dismiss();
                            }
                            Toast.makeText(VerFotos.this,t.getMessage().toString(),Toast.LENGTH_SHORT).show();
                        }

                    }
                });

        }catch(Exception e){
            String r;
            r=e.getMessage();
            r=r;
        }
    }

}
