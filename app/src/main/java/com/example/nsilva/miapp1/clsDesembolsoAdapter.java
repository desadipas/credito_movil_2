package com.example.nsilva.miapp1;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

/**
 * Created by nsilva on 27/05/2018.
 */

public class clsDesembolsoAdapter extends BaseAdapter {

    private static ArrayList<clsDesembolso> searchArrayList;
    private LayoutInflater mInflater;

    static class ViewHolder {
        TextView txtcredito;
        TextView txtdni;
        TextView txtcliente;
        TextView txtprestamo;
        TextView  txttasa;
        TextView  txtCuotas;
        TextView  txtMontoCuota;
        TextView  txtasesor;
    }

    public clsDesembolsoAdapter(Context context, ArrayList<clsDesembolso> results) {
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
        clsDesembolsoAdapter.ViewHolder holder;
        if (convertView == null) {
            convertView = mInflater.inflate(R.layout.lytdesembolso, null);
            holder = new clsDesembolsoAdapter.ViewHolder();
            holder.txtcredito = (TextView) convertView.findViewById(R.id.txtcredito);
            holder.txtdni = (TextView) convertView.findViewById(R.id.txtdni);
            holder.txtcliente = (TextView) convertView.findViewById(R.id.txtcliente);
            holder.txtprestamo = (TextView) convertView.findViewById(R.id.txtprestamo);
            holder.txttasa = (TextView) convertView.findViewById(R.id.txttasa);
            holder.txtCuotas = (TextView) convertView.findViewById(R.id.txtCuotas);
            holder.txtMontoCuota = (TextView) convertView.findViewById(R.id.txtMontoCuota);
            holder.txtasesor = (TextView) convertView.findViewById(R.id.txtasesor);


            convertView.setTag(holder);
        } else {
            holder = (clsDesembolsoAdapter.ViewHolder) convertView.getTag();
        }

        holder.txtcredito.setText("Credito: " + searchArrayList.get(position).GetCredito());
        holder.txtdni.setText("DNI: " + searchArrayList.get(position).GetDNI());
        holder.txtcliente.setText("Cliente: " + searchArrayList.get(position).GetCliente());
        holder.txtprestamo.setText("Prestamo : " + searchArrayList.get(position).GetPrestamo());
        holder.txttasa.setText("Estado: " + searchArrayList.get(position).GetTasa());
        holder.txtCuotas.setText(searchArrayList.get(position).GetCuotas());
        holder.txtMontoCuota.setText(searchArrayList.get(position).GetMontoCuota());
        holder.txtasesor.setText(searchArrayList.get(position).GetAsesor());

        try{


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


        return convertView;
    }


}
