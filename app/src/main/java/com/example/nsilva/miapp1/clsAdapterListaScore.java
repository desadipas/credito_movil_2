package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class clsAdapterListaScore  extends RecyclerView.Adapter<clsAdapterListaScore.ViewHolder>  {

    Context context;
    private ProgressDialog pd = null;
    public ClaseGlobal G;

    private static ArrayList<clsScoreDetalle> searchArrayList;


    static class ViewHolder extends RecyclerView.ViewHolder{

        TextView txtperfil;
        TextView txtindicador;
        TextView txtvalor;
        TextView txtrango;
        TextView txtpuntaje;
        TextView txtpeso;
        TextView txtponderado;

        public ViewHolder(View v) {
            super(v);
            txtindicador = (TextView) v.findViewById(R.id.txtindicador);
            txtrango = (TextView) v.findViewById(R.id.txtrango);
            txtponderado = (TextView) v.findViewById(R.id.txtponderado);

        }

    }


    public clsAdapterListaScore(ArrayList<clsScoreDetalle> results) {

        searchArrayList = results;

    }


    @Override
    public clsAdapterListaScore.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.lytscore, parent, false);
        context=v.getContext();
        clsAdapterListaScore.ViewHolder viewHolder = new clsAdapterListaScore.ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(clsAdapterListaScore.ViewHolder holder, final int position) {

        holder.txtindicador.setText( String.valueOf( searchArrayList.get(position).cIndicador));
        holder.txtrango.setText( String.valueOf( searchArrayList.get(position).cRango));
        holder.txtponderado.setText( String.valueOf( searchArrayList.get(position).cPuntajePonderado));

    }

    @Override
    public int getItemCount() {
        return searchArrayList.size();
    }

}
