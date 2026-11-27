package com.example.nsilva.miapp1;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.eTasacion;

import java.util.List;

public class clsAdaptaerListatasacion extends RecyclerView.Adapter<clsAdaptaerListatasacion.ViewHolder>  {

    AppDatabas appDatabase;
    Context context;
    private static List<eTasacion> searchArrayList;
    public TextView lblPrestamoMax;

    static class ViewHolder extends RecyclerView.ViewHolder{

        ImageButton cmddel;
        TextView lblmarca;
        TextView lblmodelo;
        TextView lblprestamo;


        public ViewHolder(View v) {
            super(v);

            cmddel = (ImageButton) v.findViewById(R.id.cmddel);
            lblmarca=(TextView) v.findViewById(R.id.lblmarca);
            lblmodelo=(TextView) v.findViewById(R.id.lblmodelo);
            lblprestamo=(TextView) v.findViewById(R.id.lblprestamo);
        }

    }


    public clsAdaptaerListatasacion(List<eTasacion> results, TextView plblPrestamoMax, Context pcontext) {

        context=pcontext;
        searchArrayList = results;

        int i;
        Double nMonto=0.0;
        for(i=0;i<=searchArrayList .size()-1;i++){
            nMonto=nMonto+searchArrayList.get(i).nMontoTasado;
        }
        lblPrestamoMax=plblPrestamoMax;
        lblPrestamoMax.setText(String.valueOf(nMonto));

    }

    @Override
    public clsAdaptaerListatasacion.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.lyttasacion, parent, false);
        clsAdaptaerListatasacion.ViewHolder viewHolder = new clsAdaptaerListatasacion.ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(clsAdaptaerListatasacion.ViewHolder holder, final int position) {
        holder.lblmarca.setText("Marca: " + searchArrayList.get(position).cNomMarca);
        holder.lblmodelo.setText("Modelo: " + searchArrayList.get(position).cNomModelo);
        holder.lblprestamo.setText("Prestamo: " + Double.valueOf(searchArrayList.get(position).nMontoTasado));

        holder.cmddel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                appDatabase = AppDatabas.getIntance(context);
                appDatabase.GetTasacionDAO().EliminaTasacion(searchArrayList.get(position).nID);
                appDatabase.GetTasacionimagenesDAO().EliminaImagenes(searchArrayList.get(position).nID);

                searchArrayList.remove(position);
                int i;
                Double nMonto=0.0;
                for(i=0;i<=searchArrayList .size()-1;i++){
                    nMonto=nMonto+searchArrayList.get(i).nMontoTasado;
                }
                lblPrestamoMax.setText(String.valueOf(nMonto));

                notifyItemRemoved(position);


            }
        });


    }

    @Override
    public int getItemCount() {
        return searchArrayList.size();
    }




}
