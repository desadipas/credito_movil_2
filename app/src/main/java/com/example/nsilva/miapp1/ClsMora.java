package com.example.nsilva.miapp1;

import android.content.Context;
import android.graphics.Color;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

/**
 * Created by nsilva on 20/01/2018.
 */

public class ClsMora extends BaseAdapter {

    private static ArrayList<Mora> searchArrayList;
    private LayoutInflater mInflater;

    static class ViewHolder {
        TextView TxtDiasAtraso;
        TextView txtDNI;
        TextView txtCliente;
        TextView TxtFecCompromiso;
        TextView TxtUltimaGestion;
        TextView TxtMontoComp;
        TextView TxtComent;
    }

    public ClsMora(Context context, ArrayList<Mora> results) {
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
        ClsMora.ViewHolder holder;
        if (convertView == null) {
            convertView = mInflater.inflate(R.layout.lytlistamora, null);
            holder = new ViewHolder();
            holder.txtDNI = (TextView) convertView.findViewById(R.id.TxtDNI);
            holder.txtCliente = (TextView) convertView.findViewById(R.id.TxtCliente);
            holder.TxtFecCompromiso = (TextView) convertView.findViewById(R.id.TxtFecCompromiso);
            holder.TxtUltimaGestion = (TextView) convertView.findViewById(R.id.TxtUltimaGestion);
            holder.TxtMontoComp = (TextView) convertView.findViewById(R.id.TxtMontoComp);
            holder.TxtComent = (TextView) convertView.findViewById(R.id.TxtComent);
            holder.TxtDiasAtraso = (TextView) convertView.findViewById(R.id.TxtDiasAtraso);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.txtDNI.setText("DNI: " + searchArrayList.get(position).GetDNI());
        holder.txtCliente.setText("Cliente: " + searchArrayList.get(position).GetCliente());
        holder.TxtFecCompromiso.setText("Fecha Compromiso: " + searchArrayList.get(position).GetFecCompromiso());
        holder.TxtUltimaGestion.setText("Ultima Gestion: " + searchArrayList.get(position).GetUlrimaGestion());
        holder.TxtMontoComp.setText("Monto Compromiso: " + searchArrayList.get(position).GetMontoComp());
        holder.TxtComent.setText("Comentario: " + searchArrayList.get(position).GetComent());
        holder.TxtDiasAtraso.setText("Dias Atraso: " + searchArrayList.get(position).GetDiasAtraso());



        return convertView;
    }


}
