package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.nsilva.miapp1.entidad.eSBSHist;

import java.text.SimpleDateFormat;
import java.util.List;

public class clsAdapterSBS extends RecyclerView.Adapter<clsAdapterSBS.ViewHolder>  {

    Context context;
    private ProgressDialog pd = null;
    public ClaseGlobal G;

    private static List<eSBSHist> searchArrayList;

    static class ViewHolder extends RecyclerView.ViewHolder{

        TextView txtfecha;
        TextView txtcantidad;
        TextView txtcalif0;
        TextView txtcalif1;
        TextView txtcalif2;
        TextView txtcalif3;
        TextView txtcalif4;

        public ViewHolder(View v) {
            super(v);
            txtfecha = (TextView) v.findViewById(R.id.txtfecha );
            txtcantidad = (TextView) v.findViewById(R.id.txtcantidad);
            txtcalif0 = (TextView) v.findViewById(R.id.txtcalif0);
            txtcalif1 = (TextView) v.findViewById(R.id.txtcalif1);
            txtcalif2 = (TextView) v.findViewById(R.id.txtcalif2);
            txtcalif3 = (TextView) v.findViewById(R.id.txtcalif3);
            txtcalif4 = (TextView) v.findViewById(R.id.txtcalif4);


        }

    }

    public clsAdapterSBS(List<eSBSHist> results) {

        searchArrayList = results;

    }


    @Override
    public clsAdapterSBS.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.lytsbs, parent, false);
        context=v.getContext();
        clsAdapterSBS.ViewHolder viewHolder = new clsAdapterSBS.ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(clsAdapterSBS.ViewHolder holder, final int position) {
        SimpleDateFormat F=new SimpleDateFormat("dd/MM/yyyy");
        holder.txtfecha.setText(F.format(searchArrayList.get(position).Fec_rep));
        holder.txtcantidad.setText(String.valueOf(searchArrayList.get(position).Can_Ents));
        holder.txtcalif0.setText(String.valueOf(searchArrayList.get(position).Calif_0));
        holder.txtcalif1.setText(String.valueOf(searchArrayList.get(position).Calif_1));
        holder.txtcalif2.setText(String.valueOf(searchArrayList.get(position).Calif_2));
        holder.txtcalif3.setText(String.valueOf(searchArrayList.get(position).Calif_3));
        holder.txtcalif4.setText(String.valueOf(searchArrayList.get(position).Calif_4));

    }

    @Override
    public int getItemCount() {
        return searchArrayList.size();
    }

}
