package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.AsyncTask;
import android.os.StrictMode;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

import java.util.ArrayList;

public class clsAdapterListaGruposPorDesembolsar extends RecyclerView.Adapter<clsAdapterListaGruposPorDesembolsar.ViewHolder> {


    Context context;
    public ProgressDialog pd = null;
    public ClaseGlobal G;
    private static ArrayList<clsGrupoComunal> searchArrayList;
    public TaskProgressBar MyProg;
    public  clsGrupoComunal GCLote;
    public  int nPosicion;


    static class ViewHolder extends RecyclerView.ViewHolder{

        TextView lblGrupo;
        TextView lblnumprestamos;
        TextView lblMontoPrestamo;
        TextView lblasesor;

        public ViewHolder(View v) {
            super(v);
            lblGrupo = (TextView) v.findViewById(R.id.lblGrupo );
            lblnumprestamos = (TextView) v.findViewById(R.id.lblnumprestamos);
            lblMontoPrestamo = (TextView) v.findViewById(R.id.lblMontoPrestamo);
            lblasesor = (TextView) v.findViewById(R.id.lblasesor);

        }

    }


    public clsAdapterListaGruposPorDesembolsar(ArrayList<clsGrupoComunal> results, ClaseGlobal pGlobal) {
        G=pGlobal;
        searchArrayList = results;

    }


    @Override
    public clsAdapterListaGruposPorDesembolsar.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.lytdesembolsogrupal, parent, false);
        context=v.getContext();
        clsAdapterListaGruposPorDesembolsar.ViewHolder viewHolder = new clsAdapterListaGruposPorDesembolsar.ViewHolder(v);
        return viewHolder;
    }

    public void EjecutarDesembols(String psCodAge, String psCodCred){

        final String Metodo = "Movil2_RegistraDesembolsoPorProducto";
        final String namespace = "http://tempuri.org/";
        final String accionSoap = "http://tempuri.org/Movil2_RegistraDesembolsoPorProducto";

        String url = G.GetURL();

        try {


            SoapObject request = new SoapObject(namespace, Metodo);
            request.addProperty("psCodUsu", G.GetUser()); // Paso parametros al WS
            request.addProperty("psCodage", psCodAge); // Paso parametros al WS
            request.addProperty("psCodcred", psCodCred); // Paso parametros al WS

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
            sData=obj1.getProperty(0).toString();

            Toast.makeText(context, sData, Toast.LENGTH_LONG).show();

        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

    }

    public void EjecutaDesembolsoLote(clsGrupoComunal pGC){
        int i;

        for (i=0;i<pGC.ListaSocios.size()-1;i++){

            EjecutarDesembols(String.valueOf( pGC.ListaSocios.get(i).nCodAge),String.valueOf(pGC.ListaSocios.get(i).nCodCred));

        }

        if (pd != null) {
            pd.dismiss();
        }

        searchArrayList.remove(nPosicion);
        Toast.makeText(context, "Proceso Finalizado, Refrescar Bandeja", Toast.LENGTH_LONG).show();
        notifyItemRemoved(nPosicion);


    }

    @Override
    public void onBindViewHolder(clsAdapterListaGruposPorDesembolsar.ViewHolder holder, final int position) {

        int i;
        Double nPrestamo;

        nPrestamo=0.0;
        for (i=0;i<searchArrayList.get(position).ListaSocios.size()-1;i++){

            nPrestamo=nPrestamo+searchArrayList.get(position).ListaSocios.get(i).nMontoPrestamo;

        }

        holder.lblGrupo.setText( searchArrayList.get(position).cNombre);
        holder.lblnumprestamos.setText("Numero de Prestamos: " + String.valueOf(searchArrayList.get(position).ListaSocios.size()));
        holder.lblMontoPrestamo.setText("Prestamo : " + String.valueOf(nPrestamo));
        holder.lblasesor.setText("Aesor: " + searchArrayList.get(position).sCodUsuCob);

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                nPosicion=position;

                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                builder
                        .setTitle("Atencion!!!")
                        .setMessage("Se va a Desembolsar el Grupo : " + searchArrayList.get(position).cNombre + ", Desea Continuar?")
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                //Yes button clicked, do something

                                pd = ProgressDialog.show(context, "Procesando", "Espere unos segundos...", true, false);

                                GCLote=searchArrayList.get(position);
                                MyProg=new TaskProgressBar();
                                MyProg.execute("tarea 1");


                            }
                        })
                        .setNegativeButton("No", null)						//Do nothing on no
                        .show();


            }
        });

    }

    @Override
    public int getItemCount() {
        return searchArrayList.size();
    }


    private  class  TaskProgressBar extends AsyncTask<String, Integer, String> {

        @Override
        protected String doInBackground(String... strings) {

            EjecutaDesembolsoLote(GCLote);

            return null;
        }

        @Override
        protected void onPreExecute(){


        }

        @Override
        protected void onPostExecute(String result) {


        }

        @Override
        protected void onProgressUpdate(Integer... values) {

        }

    }

}
