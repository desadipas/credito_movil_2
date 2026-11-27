package com.example.nsilva.miapp1;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.StrictMode;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

public class SubirProdDetalles extends AppCompatActivity {
    public ClaseGlobal G;
    public String sProd;
    public String sCodEval;
    public String sNuevo;
    public String sCliente;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_subir_prod_detalles);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        sProd=intent.getStringExtra("sCodProd");
        sCodEval=intent.getStringExtra("CodEval");
        sNuevo=intent.getStringExtra("sNuevo");
        sCliente=intent.getStringExtra("sCliente");

        if (sNuevo.compareTo("0")==0) {
            CargaProducto();

            EditText TxtData = (EditText)findViewById(R.id.TxtNomProd);
            TxtData.setEnabled(false);
            TxtData = (EditText)findViewById(R.id.TxtMontoVenta);
            TxtData.setEnabled(false);
            TxtData = (EditText)findViewById(R.id.TxtMontoGan);
            TxtData.setEnabled(false);
            Button Boton = (Button) findViewById(R.id.CmdAceptar);
            Boton.setEnabled(false);

        }else {

            EditText TxtData = (EditText)findViewById(R.id.TxtNomProd);
            TxtData.setEnabled(true);
            TxtData.setText("");
            TxtData = (EditText)findViewById(R.id.TxtMontoVenta);
            TxtData.setEnabled(true);
            TxtData.setText("");
            TxtData = (EditText)findViewById(R.id.TxtMontoGan);
            TxtData.setEnabled(true);
            TxtData.setText("");
            Button Boton = (Button) findViewById(R.id.CmdAceptar);
            Boton.setEnabled(true);

        }


    }

    public void CargaProducto(){

        final String Metodo = "RecuperaProductosDetalle";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/RecuperaProductosDetalle";


        String url = G.GetURL();

        try {

            // Modelo el request
            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psCodEval", sCodEval);
            request.addProperty("psCodProd", sProd);


            // Modelo el Sobre
            SoapSerializationEnvelope sobre = new SoapSerializationEnvelope(SoapEnvelope.VER11);
            sobre.dotNet = true;
            sobre.setOutputSoapObject(request);

            StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
            StrictMode.setThreadPolicy(policy);

            // Modelo el transporte
            HttpTransportSE transporte = new HttpTransportSE(url);

            // Llamada
            transporte.call(accionSoap, sobre);

            SoapObject obj1 = (SoapObject) sobre.getResponse();

            EditText TxtData = (EditText)findViewById(R.id.TxtNomProd);
            TxtData.setText(obj1.getProperty(0).toString());
            TxtData = (EditText)findViewById(R.id.TxtMontoVenta);
            TxtData.setText(obj1.getProperty(2).toString());

            TxtData = (EditText)findViewById(R.id.TxtMontoGan);

            Double PV;
            Double PC;
            Double GAN;
            PV=Double.parseDouble(obj1.getProperty(2).toString());
            PC=Double.parseDouble(obj1.getProperty(1).toString());
            GAN=(PV-PC);

            TxtData.setText(String.valueOf(GAN));


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }

    public static boolean isNumeric(String str)
    {
        try
        {
            double d = Double.parseDouble(str);
        }
        catch(NumberFormatException nfe)
        {
            return false;
        }
        return true;
    }


    public Boolean ValidaDatos(){

        EditText TxtData = (EditText)findViewById(R.id.TxtNomProd);

        if (TxtData.getText().toString().trim().length()==0){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Ingrese el Nombre del Producto")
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

            TxtData.requestFocus();
            return  false;

        }

        TxtData = (EditText)findViewById(R.id.TxtMontoVenta);

        if (isNumeric( TxtData.getText().toString())==false){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Monto de Venta Incorrecto")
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

            TxtData.requestFocus();
            return  false;

        }

        TxtData = (EditText)findViewById(R.id.TxtMontoGan);

        if (isNumeric( TxtData.getText().toString())==false){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Monto de Ganancia Incorrecto")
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

            TxtData.requestFocus();
            return  false;

        }


        return  true;
    }

    public void GrabaDatos(View view){


        final String Metodo = "RegistraProdutoDetalle";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/RegistraProdutoDetalle";

        if (ValidaDatos()==false) {
            return;
        }

        String url = G.GetURL();

        try {

            // Modelo el request
            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("sCodEval", sCodEval);

            Double PV;
            Double PC;
            Double GAN;

            EditText TxtData = (EditText)findViewById(R.id.TxtNomProd);
            request.addProperty("psNomProd", TxtData.getText().toString());
            TxtData = (EditText)findViewById(R.id.TxtMontoVenta);
            request.addProperty("psMontoventa", TxtData.getText().toString());
            PV=Double.parseDouble(TxtData.getText().toString());

            TxtData = (EditText)findViewById(R.id.TxtMontoGan);
            GAN=Double.parseDouble(TxtData.getText().toString());
            PC=(PV-GAN);

            request.addProperty("psMontoCosto", PC.toString());


            // Modelo el Sobre
            SoapSerializationEnvelope sobre = new SoapSerializationEnvelope(SoapEnvelope.VER11);
            sobre.dotNet = true;
            sobre.setOutputSoapObject(request);

            StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
            StrictMode.setThreadPolicy(policy);

            // Modelo el transporte
            HttpTransportSE transporte = new HttpTransportSE(url);

            // Llamada
            transporte.call(accionSoap, sobre);

            SoapObject obj1 = (SoapObject) sobre.getResponse();
            if (obj1.getProperty(0).toString().trim().compareTo("1")==0){
/*
                Intent intent = new Intent(this, SubirProducto.class);
                intent.putExtra("DatosGloables", G);
                intent.putExtra("Cliente", sCliente);
                intent.putExtra("CodEval", sCodEval);
                startActivity(intent);
*/
                this.finish();
            }
            else{

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage(obj1.getProperty(1).toString().trim())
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


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }
}
