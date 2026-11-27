package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class clsAdapterCanceladosHoy extends RecyclerView.Adapter<clsAdapterCanceladosHoy.ViewHolder>  {

    Context context;
    private ProgressDialog pd = null;
    public ClaseGlobal G;

    private static ArrayList<clsLstCancelados> searchArrayList;


    static class ViewHolder extends RecyclerView.ViewHolder{

        TextView txtfecha;
        TextView txtcredito;
        TextView txtdoc;
        TextView txtcliente;
        TextView txtprestamo;
        TextView txtcelular;
        TextView txtdireccion;
        TextView txtdiasatraso;


        public ViewHolder(View v) {
            super(v);
            txtfecha = (TextView) v.findViewById(R.id.txtfecha );
            txtcredito = (TextView) v.findViewById(R.id.txtcredito);
            txtdoc = (TextView) v.findViewById(R.id.txtdoc);
            txtcliente = (TextView) v.findViewById(R.id.txtcliente);
            txtprestamo = (TextView) v.findViewById(R.id.txtprestamo);
            txtcelular = (TextView) v.findViewById(R.id.txtcelular);
            txtdireccion = (TextView) v.findViewById(R.id.txtdireccion);
            txtdiasatraso = (TextView) v.findViewById(R.id.txtdiasatraso);

        }

    }


    public clsAdapterCanceladosHoy(ArrayList<clsLstCancelados> results) {

        searchArrayList = results;

    }


    @Override
    public clsAdapterCanceladosHoy.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.lytcanceladoshoy, parent, false);
        context=v.getContext();
        clsAdapterCanceladosHoy.ViewHolder viewHolder = new clsAdapterCanceladosHoy.ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(clsAdapterCanceladosHoy.ViewHolder holder, final int position) {


       holder.txtfecha.setText(  searchArrayList.get(position).dFecha);

        holder.txtcredito.setText("Credito: " +  searchArrayList.get(position).ncodcred);
        holder.txtdoc.setText("Documento: " +  searchArrayList.get(position).cDoc);

        holder.txtcliente.setText("Cliente: " + searchArrayList.get(position).cCliente);

        holder.txtprestamo.setText("Prestamo: "+ searchArrayList.get(position).nPrestamo);
        holder.txtcelular.setText("Celular : " +  searchArrayList.get(position).cMovil1);
        holder.txtdireccion.setText("Direccion: " + searchArrayList.get(position).cDireccion);

        holder.txtdiasatraso.setText("Dias Atraso: "+ searchArrayList.get(position).nDiasAtraso);




    }

    @Override
    public int getItemCount() {
        return searchArrayList.size();
    }


}
