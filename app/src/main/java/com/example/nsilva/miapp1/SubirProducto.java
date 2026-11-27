package com.example.nsilva.miapp1;

import android.content.Intent;
import android.os.StrictMode;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

import java.util.ArrayList;
import java.util.List;

public class SubirProducto extends AppCompatActivity  implements AdapterView.OnItemClickListener {

    public ClaseGlobal G;
    public String sCliente;
    public List<String> ArrProductos;
    public String sCodEval;
    public String sProd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_subir_producto);

        Intent intent = getIntent();
        G = (ClaseGlobal)getIntent().getExtras().getSerializable("DatosGloables");
        sCliente=intent.getStringExtra("Cliente");
        sCodEval=intent.getStringExtra("CodEval");

        TextView lblData = (TextView)findViewById(R.id.lblCliente);
        lblData.setText(sCliente.toString());

        CargaProductos();

        ListView ListaData = (ListView)findViewById(R.id.LstProd);
        ListaData.setOnItemClickListener(this);

    }


    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        Integer i;

        switch (parent.getId()){
            case R.id.LstProd:

                ListView ListaData = (ListView)findViewById(R.id.LstProd);
                sProd = ListaData.getItemAtPosition(position).toString().substring(ListaData.getItemAtPosition(position).toString().length()-10).toString().trim();

                Intent intent = new Intent(this, SubirProdDetalles.class);
                intent.putExtra("DatosGloables", G);
                intent.putExtra("CodEval", sCodEval);
                intent.putExtra("sCodProd", sProd);
                intent.putExtra("sNuevo", "0");
                startActivity(intent);


                break;



        }
    }

    @Override
    protected void onStart() {
        super.onStart();

        CargaProductos();
    }


    public void Refrescar(View view){
        CargaProductos();
    }
    public void NuevoProducto(View view){

        Intent intent = new Intent(this, SubirProdDetalles.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("CodEval", sCodEval);
        intent.putExtra("sCodProd", sProd);
        intent.putExtra("sNuevo", "1");

        TextView LblData = (TextView)findViewById(R.id.lblCliente);
        intent.putExtra("sCliente", LblData.getText().toString());

        startActivity(intent);

        CargaProductos();

}

    public void CargaProductos(){

        final String Metodo = "RecuperaProductos";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/RecuperaProductos";


        String url = G.GetURL();

        try {

            // Modelo el request
            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psCodEval", sCodEval); // Paso parametros al WS
            //request.addProperty("sUser", G.GetUser()); // Paso parametros al WS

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

            ArrProductos= new ArrayList<>();
            Integer i;
            for (i = 0; i < obj1.getPropertyCount() - 1; i++) {

                ArrProductos.add(obj1.getProperty(i).toString());
            }

            ListView ListaData = (ListView)findViewById(R.id.LstProd);

            ArrayAdapter adapter = new ArrayAdapter<String>(this,
                    android.R.layout.simple_spinner_dropdown_item, ArrProductos);
            ListaData.setAdapter(adapter);



        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }



}
