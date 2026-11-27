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

public class clsAdapterBonosupervisor extends RecyclerView.Adapter<clsAdapterBonosupervisor.ViewHolder> {

    Context context;
    private ProgressDialog pd = null;

    private static ArrayList<clsCreditosVencidosNuevos> searchArrayList;


    static class ViewHolder extends RecyclerView.ViewHolder{

        TextView txtcredito;
        TextView txtfecvig;
        TextView txtcliente;
        TextView txtdiasatraso;
        TextView txtsaldo;
        TextView txtasesor;

        public ViewHolder(View v) {
            super(v);
            txtcredito = (TextView) v.findViewById(R.id.txtcredito );
            txtfecvig = (TextView) v.findViewById(R.id.txtfecvig);
            txtcliente = (TextView) v.findViewById(R.id.txtcliente);
            txtdiasatraso = (TextView) v.findViewById(R.id.txtdiasatraso);
            txtsaldo = (TextView) v.findViewById(R.id.txtsaldo);
            txtasesor = (TextView) v.findViewById(R.id.txtasesor);

        }

    }


    public clsAdapterBonosupervisor(ArrayList<clsCreditosVencidosNuevos> results) {

        searchArrayList = results;

    }


    @Override
    public clsAdapterBonosupervisor.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.lytdetallebonosup, parent, false);
        context=v.getContext();
        clsAdapterBonosupervisor.ViewHolder viewHolder = new clsAdapterBonosupervisor.ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(clsAdapterBonosupervisor.ViewHolder holder, final int position) {

        SimpleDateFormat simpleDateFormat;
        simpleDateFormat=new SimpleDateFormat("dd/MM/yyyy");

        DecimalFormat numberFormat = new DecimalFormat("######,###.##");

        holder.txtfecvig.setText( simpleDateFormat.format(searchArrayList.get(position).dFecVig));
        holder.txtcredito.setText(String.valueOf(searchArrayList.get(position).nCodCred));
        holder.txtcliente.setText(searchArrayList.get(position).cCliente);
        holder.txtdiasatraso.setText(String.valueOf(searchArrayList.get(position).nDiasAtraso));
        holder.txtsaldo.setText(numberFormat.format(searchArrayList.get(position).nSaldok));
        holder.txtasesor.setText(searchArrayList.get(position).cCodUsuCob);

    }

    @Override
    public int getItemCount() {
        return searchArrayList.size();
    }

}
