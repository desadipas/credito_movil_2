package com.example.nsilva.miapp1;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class clsCredKeynuaAdapter extends BaseAdapter {

    private static ArrayList<clsCredKeynua> searchArrayList;
    private LayoutInflater mInflater;

    static class ViewHolder {
        TextView txtsCodCred;
        TextView txtcEstado;
        TextView txtcDocumento;
        TextView txtcCliente;
        TextView  txtcMonto;
        TextView  txtcReconoc_Facial;
        TextView  txtcAmpliacion;

    }

    public clsCredKeynuaAdapter(Context context, ArrayList<clsCredKeynua> results) {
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
        clsCredKeynuaAdapter.ViewHolder holder;
        if (convertView == null) {
            convertView = mInflater.inflate(R.layout.lytcredkeynua, null);
            holder = new clsCredKeynuaAdapter.ViewHolder();
            holder.txtsCodCred = (TextView) convertView.findViewById(R.id.txtsCodCred);
            holder.txtcEstado = (TextView) convertView.findViewById(R.id.txtcEstado);
            holder.txtcDocumento = (TextView) convertView.findViewById(R.id.txtcDocumento);
            holder.txtcCliente = (TextView) convertView.findViewById(R.id.txtcCliente);
            holder.txtcMonto = (TextView) convertView.findViewById(R.id.txtcMonto);
            holder.txtcReconoc_Facial = (TextView) convertView.findViewById(R.id.txtcReconoc_Facial);
            holder.txtcAmpliacion = (TextView) convertView.findViewById(R.id.txtcAmpliacion);


            convertView.setTag(holder);
        } else {
            holder = (clsCredKeynuaAdapter.ViewHolder) convertView.getTag();
        }

        holder.txtsCodCred.setText("Credito: " + searchArrayList.get(position).sCodCred);
        holder.txtcEstado.setText("Estado: " + searchArrayList.get(position).cEstado);
        holder.txtcDocumento.setText("Documento : " + searchArrayList.get(position).cDocumento);
        holder.txtcCliente.setText("Cliente : " + searchArrayList.get(position).cCliente);
        holder.txtcMonto.setText("Prestamo : " + searchArrayList.get(position).cMonto);
        holder.txtcReconoc_Facial.setText("Reconocimiento facial : " + searchArrayList.get(position).cReconoc_Facial);
        holder.txtcAmpliacion.setText("Ampliacion : " + searchArrayList.get(position).cAmpliacion);

        try{


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


        return convertView;
    }

}
