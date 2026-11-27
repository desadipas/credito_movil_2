package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

public class clsAdapterItemBonoCobranza extends RecyclerView.Adapter<clsAdapterItemBonoCobranza.ViewHolder> {

    Context context;
    private ProgressDialog pd = null;

    private static ArrayList<clsBonoXCobranza> searchArrayList;


    static class ViewHolder extends RecyclerView.ViewHolder{

        TextView txtfecha;
        TextView txtmonto;
        TextView txtmontopago;
        TextView txtbono;

        public ViewHolder(View v) {
            super(v);
            txtfecha = (TextView) v.findViewById(R.id.txtfecha );
            txtmonto = (TextView) v.findViewById(R.id.txtmonto);
            txtmontopago = (TextView) v.findViewById(R.id.txtmontopago);
            txtbono = (TextView) v.findViewById(R.id.txtbono);

        }

    }


    public clsAdapterItemBonoCobranza(ArrayList<clsBonoXCobranza> results) {

        searchArrayList = results;

    }


    @Override
    public clsAdapterItemBonoCobranza.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.lytbonocobranzadiaria, parent, false);
        context=v.getContext();
        clsAdapterItemBonoCobranza.ViewHolder viewHolder = new clsAdapterItemBonoCobranza.ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(clsAdapterItemBonoCobranza.ViewHolder holder, final int position) {

        SimpleDateFormat simpleDateFormat;
        simpleDateFormat=new SimpleDateFormat("dd/MM/yyyy");

        DecimalFormat numberFormat = new DecimalFormat("#.00");


        holder.txtfecha.setText( simpleDateFormat.format(searchArrayList.get(position).dFecha));
        holder.txtmonto.setText(numberFormat.format(searchArrayList.get(position).nMontoCobrado));
        holder.txtmontopago.setText(numberFormat.format(searchArrayList.get(position).nMontoPagado));
        holder.txtbono.setText(numberFormat.format(searchArrayList.get(position).nBonoGenerado));
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


            }
        });

    }

    @Override
    public int getItemCount() {
        return searchArrayList.size();
    }






}
