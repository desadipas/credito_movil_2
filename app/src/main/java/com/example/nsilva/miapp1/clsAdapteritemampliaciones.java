package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.nsilva.miapp1.entidad.clsItemAmpliacion;
import com.example.nsilva.miapp1.entidad.eAmpliaciones;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

public class clsAdapteritemampliaciones extends RecyclerView.Adapter<clsAdapteritemampliaciones.ViewHolder>  {

    Context context;
    private ProgressDialog pd = null;
    public ClaseGlobal G;
    SimpleDateFormat df;
    Double nLatitud;
    Double nLongitud;
    Double nLatNeg;
    Double nLongNeg;
    Double  nLatNeg_2;
    Double nLongNeg_2;

    private static ArrayList<clsItemAmpliacion>  searchArrayList;


    static class ViewHolder extends RecyclerView.ViewHolder{

        TextView txtdni;
        TextView txtdistancia;
        TextView txtcliente;
        TextView txtdireccion;
        TextView txtrazonsocial;

        TextView txtexcedente;
        TextView txtsaldo;
        TextView txtPrestamo;
        TextView txtcuotapendiente;
        TextView txttasainteres;
        TextView txtcuotspactadas;



        Button cmdiranegocio;

        public ViewHolder(View v) {
            super(v);
            txtdni = (TextView) v.findViewById(R.id.txtdni);
            txtdistancia = (TextView) v.findViewById(R.id.txtdistancia);
            txtcliente = (TextView) v.findViewById(R.id.txtcliente);
            txtdireccion = (TextView) v.findViewById(R.id.txtdireccion);
            txtrazonsocial = (TextView) v.findViewById(R.id.txtrazonsocial);

            txtexcedente = (TextView) v.findViewById(R.id.txtexcedente);
            txtsaldo = (TextView) v.findViewById(R.id.txtsaldo);
            txtPrestamo = (TextView) v.findViewById(R.id.txtPrestamo);

            txtcuotapendiente= (TextView) v.findViewById(R.id.txtcuotapendiente);
             txttasainteres= (TextView) v.findViewById(R.id.txttasainteres);
             txtcuotspactadas= (TextView) v.findViewById(R.id.txtcuotspactadas);

            cmdiranegocio = (Button) v.findViewById(R.id.cmdiranegocio);

        }

    }


    public clsAdapteritemampliaciones(ArrayList<clsItemAmpliacion> results, Double pnLatitud, Double pnLongitud, ClaseGlobal pGlob, Context pcontext) {

        searchArrayList = results;
        nLatitud=pnLatitud;
        nLongitud=pnLongitud;
        G=pGlob;
        context=pcontext;

    }

    public void LLamaPagoCredito(eAmpliaciones Ampliacion){


        Intent intent = new Intent(context, solcredpyme.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("dni", Ampliacion.cDNI);
        context.startActivity(intent);

    }

    @Override
    public clsAdapteritemampliaciones.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.lytitemampliaciones, parent, false);
        context=v.getContext();
        clsAdapteritemampliaciones.ViewHolder viewHolder = new clsAdapteritemampliaciones.ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(clsAdapteritemampliaciones.ViewHolder holder, final int position) {
        df = new SimpleDateFormat("dd/MM/yyyy");

        Double Distancia;
        holder.txtdni.setText(searchArrayList.get(position).cDNI);
        holder.txtcliente.setText(searchArrayList.get(position).cCliente);
        holder.txtdireccion.setText(searchArrayList.get(position).cDirecNeg);
        holder.txtrazonsocial.setText(searchArrayList.get(position).cRazonSocial);

        holder.txtPrestamo.setText(String.valueOf(searchArrayList.get(position).nPrestamo));
        holder.txtsaldo.setText(String.valueOf(searchArrayList.get(position).nSaldoK));
        holder.txtexcedente.setText(String.valueOf(searchArrayList.get(position).nExcedente));

        DecimalFormat D;
        D= new DecimalFormat("###,###.##");

        holder.txtcuotspactadas.setText(String.valueOf(searchArrayList.get(position).nCuotas));
        holder.txtcuotapendiente.setText(String.valueOf(searchArrayList.get(position).nCuotaPendiente));


        holder.txttasainteres.setText(D.format(searchArrayList.get(position).nTasacomp));


        nLatNeg=searchArrayList.get(position).nLatNeg;
        nLongNeg=searchArrayList.get(position).nLongNeg;
        nLatNeg_2=Double.valueOf( nLatNeg);
        nLongNeg_2=Double.valueOf( nLongNeg);

        Distancia=G.Distancia(nLatitud, nLongitud, nLatNeg_2,nLongNeg_2);
        DecimalFormat df = new DecimalFormat("#.##");

        holder.txtdistancia.setText("A " + df.format(Distancia) + " KM");

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                int i;
                i = position;

                CargaPantallaAmpliacion(searchArrayList.get(position).cDNI);

            }
        });

        holder.cmdiranegocio.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                int i;
                i=position;

                nLatNeg=searchArrayList.get(position).nLatNeg;
                nLongNeg=searchArrayList.get(position).nLongNeg;
                nLatNeg_2=Double.valueOf( nLatNeg);
                nLongNeg_2=Double.valueOf( nLongNeg);


                LlamaRuta(nLatNeg_2,nLongNeg_2);

            }
        });

    }

    @Override
    public int getItemCount() {
        return searchArrayList.size();
    }


    public void LlamaRuta(Double pnLatitud, Double pnLongitud){
        String sLatitudAct;
        String sLongitudAct;
        String sLatitud;
        String sLongitud;

        sLatitudAct=Double.toString(nLatitud);
        sLongitudAct=Double.toString(nLongitud);

        sLatitud=Double.toString(pnLatitud);
        sLongitud=Double.toString(pnLongitud);


        Intent intent = new Intent(android.content.Intent.ACTION_VIEW,
                Uri.parse("http://maps.google.com/maps?saddr="+sLatitudAct+","+sLongitudAct+"&daddr="+sLatitud+","+sLongitud));
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        intent.addCategory(Intent.CATEGORY_LAUNCHER );
        intent.setClassName("com.google.android.apps.maps", "com.google.android.maps.MapsActivity");
        context.startActivity(intent);

    }

    public void CargaPantallaAmpliacion(String psDoc){


        Intent intent = new Intent(context, solcredpyme.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("sProd", "3");
        intent.putExtra("nAmpliado", "1");
        intent.putExtra("vDoc", psDoc);

        context.startActivity(intent);

    }



}
