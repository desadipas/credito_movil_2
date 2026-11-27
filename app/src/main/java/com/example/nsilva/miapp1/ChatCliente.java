package com.example.nsilva.miapp1;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.StrictMode;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListView;

import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

public class ChatCliente extends AppCompatActivity implements AdapterView.OnItemClickListener  {
    public ClaseGlobal G;
    public String psCliente;
    public String sNombreCliente;
    public ClsMessage oClsMessage;
    public ArrayList<ClsMessage> ArrClsMessage;
    public int nNumFila;

    Timer timer;
    TimerTask Mitarea;

    public void IniciarTimer(){

        if(timer != null){
            timer.cancel();
        }
        timer = new Timer();
        Mitarea= new TimerTask() {
            @Override
            public void run() {
                CargaClientesChats();

                runOnUiThread(new Runnable(){

                    @Override
                    public void run() {
                        ListView ListaData = (ListView)findViewById(R.id.list_of_messages);
                        ListaData.setAdapter(new ClsAdapMessage(getApplicationContext(),ArrClsMessage));
                        ListaData.setSelection(nNumFila);

                    }});
            }
        };

        //singleshot delay 1000 ms
        timer.schedule(Mitarea, 1000,3000);

    }

    public void DetenerTimer(){

        if (timer!=null){
            timer.cancel();
            timer = null;
        }

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat_cliente);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        psCliente=intent.getStringExtra("sCodUsuCliente");
        sNombreCliente=intent.getStringExtra("sNomCliente");
        //CargaClientesChats();

        IniciarTimer();

        FloatingActionButton fab =
                (FloatingActionButton)findViewById(R.id.fab);

        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                EditText input = (EditText)findViewById(R.id.input);

                EnviarMensaje();
                CargaClientesChats();
                // Clear the input
                input.setText("");
            }
        });



    }


    public void EnviarMensaje(){
        int i;
        final String Metodo = "EnviarChat";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/EnviarChat";

        String url = G.GetURL();

        try {

            EditText input = (EditText)findViewById(R.id.input);

            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psCodOrigen", G.GetUser()); // Paso parametros al WS
            request.addProperty("psMensaje", input.getText().toString()); // Paso parametros al WS
            request.addProperty("psCodDest", psCliente); // Paso parametros al WS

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
            //SoapObject obj1 = (SoapObject) sobre.getResponse();


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }


    public void CargaClientesChats(){
        int i;

        final String Metodo = "RecuperaChatsDeCliente";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/RecuperaChatsDeCliente";

        String url = G.GetURL();


        try {


            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psUser", G.GetUser()); // Paso parametros al WS
            request.addProperty("psCliente", psCliente); // Paso parametros al WS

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

            //CARGA DATA
            String sData;
            ArrClsMessage=new ArrayList<>();

            for (i=0;i<obj1.getPropertyCount()-1;i++){
                oClsMessage=new ClsMessage();
                sData=obj1.getProperty(i).toString();
                //oClsMessage.SetFecha(ObtenerCampo(1,sData));
                oClsMessage.SetMensaje(ObtenerCampo(1,sData));
                oClsMessage.SetUsuario(ObtenerCampo(2,sData));
                oClsMessage.SetNombreCliente(sNombreCliente);
                ArrClsMessage.add(oClsMessage);

            }
            nNumFila=obj1.getPropertyCount()-1;
            //ListView ListaData = (ListView)findViewById(R.id.list_of_messages);
            //ListaData.setAdapter(new ClsAdapMessage(this,ArrClsMessage));
            //ListaData.setSelection(obj1.getPropertyCount()-1);
            //ListaData.setOnItemClickListener(this);

        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }

    public String ObtenerCampo(int pNumCampo, String psData){
        int i;
        int nNumCampo;

        String sValor;
        sValor="";
        nNumCampo=1;

        for (i=0;i<psData.length();i++) {

            if (psData.substring(i,i+1).compareTo(";")==0){
                if (nNumCampo==pNumCampo){
                    return sValor;
                }
                else{
                    sValor="";
                    nNumCampo=nNumCampo+1;
                }
            }
            else {
                sValor = sValor.concat(psData.substring(i, i+1));
            }

        }

        return sValor;
    }


    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

        Integer i;
        try{
            switch (parent.getId()){
                case R.id.LstChatCab:

                    /*
                    Intent intent = new Intent(this, PagoCredito.class);
                    intent.putExtra("DatosGloables", G);

                    oClsMessage=new ClsMessage();
                    oClsMessage=ArrClsMessage.get(position);
                    intent.putExtra("Mensaje", oClsMessage.GetMensaje());
                    intent.putExtra("Usuario", oClsMessage.GetUsuario());
                    startActivity(intent);
                    */

                    break;



            }
        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {

        if (keyCode == KeyEvent.KEYCODE_BACK) {

            new AlertDialog.Builder(this)
                    .setIcon(android.R.drawable.ic_dialog_alert)
                    .setTitle("Salir de Pantalla de Pagos")
                    .setMessage("Estás seguro?")
                    .setNegativeButton(android.R.string.cancel, null)// sin listener
                    .setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {// un listener que al pulsar, cierre la aplicacion
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            // Salir
                            ChatCliente.this.finish();
                        }
                    })
                    .show();

            // Si el listener devuelve true, significa que el evento esta procesado, y nadie debe hacer nada mas
            return true;
        }
        // para las demas cosas, se reenvia el evento al listener habitual
        return super.onKeyDown(keyCode, event);
    }

    @Override
    protected void onStart() {
        super.onStart();

        IniciarTimer();

    }

    @Override
    protected void onPause() {
        super.onPause();

        DetenerTimer();

    }


}
