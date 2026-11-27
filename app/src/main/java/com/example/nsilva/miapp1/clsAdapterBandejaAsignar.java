package com.example.nsilva.miapp1;

import android.content.Context;
import android.content.Intent;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;

public class clsAdapterBandejaAsignar extends RecyclerView.Adapter<clsAdapterBandejaAsignar.ViewHolder>  {
    public ClaseGlobal G;
    Context context;
    SimpleDateFormat df;

    private static ArrayList<dAsignaAsesor> searchArrayList;


    static class ViewHolder extends RecyclerView.ViewHolder{

        TextView txtcliente;
        TextView txtprestamo;

        public ViewHolder(View v) {
            super(v);
            txtcliente = (TextView) v.findViewById(R.id.txtcliente );
            txtprestamo = (TextView) v.findViewById(R.id.txtprestamo);

        }

    }


    public clsAdapterBandejaAsignar(ArrayList<dAsignaAsesor> results, Context pContex, ClaseGlobal poGlobal) {
        G=poGlobal;
        context = pContex;
        searchArrayList = results;

    }

    public void LLamaRegistraAsignaAsesor(dAsignaAsesor AsignaAsesor){



        Intent intent = new Intent(context, registraasignaasesor.class);
        intent.putExtra("DatosGloables", G);
        intent.putExtra("AsignaAsesor", AsignaAsesor);
        context.startActivity(intent);

    }

    @Override
    public clsAdapterBandejaAsignar.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.lytbandejaasigna, parent, false);
        clsAdapterBandejaAsignar.ViewHolder viewHolder = new clsAdapterBandejaAsignar.ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(clsAdapterBandejaAsignar.ViewHolder holder, final int position) {

        holder.txtcliente.setText(searchArrayList.get(position).cCliente);
        holder.txtprestamo.setText(String.valueOf(searchArrayList.get(position).nPrestamo));


        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                int i;
                i = position;

                LLamaRegistraAsignaAsesor(searchArrayList.get(position));

            }
        });

    }

    @Override
    public int getItemCount() {
        return searchArrayList.size();
    }



}
