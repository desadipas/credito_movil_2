package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import java.util.ArrayList;

public class clsAdapterListaGruposPorAprobar extends RecyclerView.Adapter<clsAdapterListaGruposPorAprobar.ViewHolder> {

    Context context;
    private ProgressDialog pd = null;
    public ClaseGlobal G;

    private static ArrayList<clsGrupoComunal> searchArrayList;


    static class ViewHolder extends RecyclerView.ViewHolder{

        TextView lblnomgrupo;
        TextView lblnomage;
        TextView lblasesor;

        public ViewHolder(View v) {
            super(v);
            lblnomgrupo = (TextView) v.findViewById(R.id.lblnomgrupo );
            lblnomage = (TextView) v.findViewById(R.id.lblnomage);
            lblasesor = (TextView) v.findViewById(R.id.lblasesor);

        }

    }


    public clsAdapterListaGruposPorAprobar(ArrayList<clsGrupoComunal> results, ClaseGlobal pGlobal) {
        G=pGlobal;
        searchArrayList = results;

    }


    @Override
    public clsAdapterListaGruposPorAprobar.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.lytaprobaciongrupo, parent, false);
        context=v.getContext();
        clsAdapterListaGruposPorAprobar.ViewHolder viewHolder = new clsAdapterListaGruposPorAprobar.ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(clsAdapterListaGruposPorAprobar.ViewHolder holder, final int position) {

        holder.lblnomgrupo.setText( searchArrayList.get(position).cNombre);
        holder.lblnomage.setText("Agencia: " + searchArrayList.get(position).sNomAge);
        holder.lblasesor.setText("Aesor: " + searchArrayList.get(position).sCodUsuCob);
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                int i;
                i=position;

                Intent intent = new Intent(view.getContext(), bandejaaprobaciongrupalitems.class);
                intent.putExtra("DatosGloables", G);
                intent.putExtra("nidgrupo", searchArrayList.get(position).nIdGrupo);
                view.getContext().startActivity(intent);



            }
        });

    }

    @Override
    public int getItemCount() {
        return searchArrayList.size();
    }



}
