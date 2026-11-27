package com.example.nsilva.miapp1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class ClsListaDeudasAdapter extends BaseAdapter {

    private static ArrayList<Deudas> searchArrayList;
    private LayoutInflater mInflater;

    static class ViewHolder {
        TextView txtfecrep;
        TextView txtEntidad;
        TextView txtmoneda;
        TextView txtdiasatraso;
        TextView  txtclasificacion;
        TextView  txtsaldo;
        TextView  txtdeuda;
    }

    public ClsListaDeudasAdapter(Context context, ArrayList<Deudas> results) {
        searchArrayList = results;
        mInflater = LayoutInflater.from(context);
    }

    public int getCount() {
        return searchArrayList.size();
    }

    public Object getItem(int position) {
        return searchArrayList.get(position);
    }
    public long getItemId(int position) {
        return position;
    }

    public View getView(int position, View convertView, ViewGroup parent) {
        ClsListaDeudasAdapter.ViewHolder holder;
        if (convertView == null) {
            convertView = mInflater.inflate(R.layout.lytdeudas, null);
            holder = new ClsListaDeudasAdapter.ViewHolder();
            holder.txtfecrep = (TextView) convertView.findViewById(R.id.txtfecrep);
            holder.txtEntidad = (TextView) convertView.findViewById(R.id.txtEntidad);
            holder.txtmoneda = (TextView) convertView.findViewById(R.id.txtmoneda);
            holder.txtdiasatraso = (TextView) convertView.findViewById(R.id.txtdiasatraso);
            holder.txtclasificacion = (TextView) convertView.findViewById(R.id.txtclasificacion);
            holder.txtsaldo = (TextView) convertView.findViewById(R.id.txtingresos);
            holder.txtdeuda = (TextView) convertView.findViewById(R.id.txtdeuda);

            convertView.setTag(holder);
        } else {
            holder = (ClsListaDeudasAdapter.ViewHolder) convertView.getTag();
        }

        holder.txtfecrep.setText("FECHA: " + searchArrayList.get(position).GetFechaReporte());
        holder.txtEntidad.setText("ENTIDAD: " + searchArrayList.get(position).GetENTIDAD());
        holder.txtmoneda.setText("MONEDA: " + searchArrayList.get(position).GetMONEDA());
        holder.txtdiasatraso.setText("DIAS ATRASO: " + searchArrayList.get(position).GetDIASATRASO());
        holder.txtclasificacion.setText("CLASIFICACION: " + searchArrayList.get(position).GetCLASIFICACION());
        holder.txtsaldo.setText("DEUDA: " + searchArrayList.get(position).GetSALDO());
        holder.txtdeuda.setText("TIPO DEUDA: " + searchArrayList.get(position).GetTIPODEUDA());


        return convertView;
    }


}
