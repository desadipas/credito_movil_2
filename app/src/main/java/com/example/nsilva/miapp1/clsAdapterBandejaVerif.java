package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.nsilva.miapp1.entidad.clsVerificacionCliente;

import java.text.DecimalFormat;
import java.util.ArrayList;

public class clsAdapterBandejaVerif extends RecyclerView.Adapter<clsAdapterBandejaVerif.ViewHolder> {

    ClaseGlobal G;
    Context context;
    private ProgressDialog pd = null;

    private static ArrayList<clsVerificacionCliente> searchArrayList;


    static class ViewHolder extends RecyclerView.ViewHolder{

        TextView txtdni;
        TextView txtnombres;
        TextView txtverifneg;
        TextView txtverifdom;
        TextView txtrecomenda;
        TextView txtdistancia;
        TextView txtprestamo;
        TextView txtusuario;
        TextView txtgrupo;

        public ViewHolder(View v) {
            super(v);
            txtdni = (TextView) v.findViewById(R.id.txtdni );
            txtnombres = (TextView) v.findViewById(R.id.txtnombres);
            txtverifneg = (TextView) v.findViewById(R.id.txtverifneg);
            txtverifdom = (TextView) v.findViewById(R.id.txtverifdom);
            txtrecomenda = (TextView) v.findViewById(R.id.txtrecomenda);
            txtdistancia = (TextView) v.findViewById(R.id.txtdistancia);
            txtprestamo = (TextView) v.findViewById(R.id.txtprestamo);
            txtusuario = (TextView) v.findViewById(R.id.txtusuario);
            txtgrupo = (TextView) v.findViewById(R.id.txtgrupo);

        }

    }


    public clsAdapterBandejaVerif(ArrayList<clsVerificacionCliente> results, ClaseGlobal pGlobal) {

        G=pGlobal;
        searchArrayList = results;

    }


    @Override
    public clsAdapterBandejaVerif.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.lytverificacionnew, parent, false);
        context=v.getContext();
        clsAdapterBandejaVerif.ViewHolder viewHolder = new clsAdapterBandejaVerif.ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(clsAdapterBandejaVerif.ViewHolder holder, final int position) {
        DecimalFormat D;
        D=new DecimalFormat("###,###.##");
        holder.txtdni.setText( searchArrayList.get(position).cDoc);
        holder.txtnombres.setText( searchArrayList.get(position).cCliente);
        holder.txtdistancia.setText(D.format(searchArrayList.get(position).nDistancia));
        holder.txtprestamo.setText( D.format(searchArrayList.get(position).nPrestampo));
        holder.txtusuario.setText( searchArrayList.get(position).cUserSolic);
        holder.txtgrupo.setText( searchArrayList.get(position).cNombreGrupo);

        if(searchArrayList.get(position).nVerifDom!=0){
            holder.txtverifdom.setText("REALIZADA");
            holder.txtverifdom.setTextColor(Color.parseColor("#28B463"));
        }else{
            holder.txtverifdom.setText("NO REALIZADA");
            holder.txtverifdom.setTextColor(Color.parseColor("#E74C3C"));
        }

        if(searchArrayList.get(position).nVerifNeg!=0){
            holder.txtverifneg.setText("REALIZADA");
            holder.txtverifneg.setTextColor(Color.parseColor("#28B463"));
        }else{
            holder.txtverifneg.setText("NO REALIZADA");
            holder.txtverifneg.setTextColor(Color.parseColor("#E74C3C"));
        }

        if(searchArrayList.get(position).nResultado!=0){
            holder.txtrecomenda.setText("REALIZADA");
            holder.txtrecomenda.setTextColor(Color.parseColor("#28B463"));
        }else{
            holder.txtrecomenda.setText("NO REALIZADA");
            holder.txtrecomenda.setTextColor(Color.parseColor("#E74C3C"));
        }


        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(view.getContext(), verificacioncliente.class);
                intent.putExtra("DatosGloables", G);
                intent.putExtra("ncodcred", searchArrayList.get(position).nCodCred);

                view.getContext().startActivity(intent);

            }
        });

    }

    @Override
    public int getItemCount() {
        return searchArrayList.size();
    }


}
