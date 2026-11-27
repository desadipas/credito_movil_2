package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.nsilva.miapp1.entidad.eSBSHistDet;

import java.text.DecimalFormat;
import java.util.List;

public class clsAdapterSBSDet extends RecyclerView.Adapter<clsAdapterSBSDet.ViewHolder>  {

    Context context;
    private ProgressDialog pd = null;
    public ClaseGlobal G;

    private static List<eSBSHistDet> searchArrayList;

    static class ViewHolder extends RecyclerView.ViewHolder{

        TextView txtentidad;
        TextView txtdeuda;
        TextView txtdiasatraso;

        public ViewHolder(View v) {
            super(v);
            txtentidad = (TextView) v.findViewById(R.id.txtentidad );
            txtdeuda = (TextView) v.findViewById(R.id.txtdeuda);
            txtdiasatraso = (TextView) v.findViewById(R.id.txtdiasatraso);


        }

    }

    public clsAdapterSBSDet(List<eSBSHistDet> results) {

        searchArrayList = results;

    }


    @Override
    public clsAdapterSBSDet.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.lytsbsdet, parent, false);
        context=v.getContext();
        clsAdapterSBSDet.ViewHolder viewHolder = new clsAdapterSBSDet.ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(clsAdapterSBSDet.ViewHolder holder, final int position) {

        DecimalFormat D=new DecimalFormat("###,###.##");
        holder.txtentidad.setText(searchArrayList.get(position).nombre);
        holder.txtdeuda.setText(D.format(searchArrayList.get(position).nDeuda));
        holder.txtdiasatraso.setText(searchArrayList.get(position).clasificacion);
    }

    @Override
    public int getItemCount() {
        return searchArrayList.size();
    }



}
