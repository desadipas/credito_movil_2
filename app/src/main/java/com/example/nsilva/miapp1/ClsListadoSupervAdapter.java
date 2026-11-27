package com.example.nsilva.miapp1;

import android.content.Context;
import android.graphics.Color;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.ArrayList;

public class ClsListadoSupervAdapter  extends BaseAdapter {

    private static ArrayList<ClsListaSuperv> searchArrayList;
    private LayoutInflater mInflater;

    static class ViewHolder {
        TextView lblcredito;
        TextView lblcliente;
        TextView lblDiasAtraso;
        TextView lblUltFecPago;
        TextView  lblDiasNoPago;
        TextView  lblprestamo;
        TextView  lblAsesor;
        TextView  lblSaldo;
        TextView  lblcuotaspend;

    }

    public ClsListadoSupervAdapter(Context context, ArrayList<ClsListaSuperv> results) {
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
        ClsListadoSupervAdapter.ViewHolder holder;
        if (convertView == null) {
            convertView = mInflater.inflate(R.layout.lytlistadosupervisor, null);
            holder = new ClsListadoSupervAdapter.ViewHolder();
            holder.lblcredito = (TextView) convertView.findViewById(R.id.lblcredito);
            holder.lblcliente = (TextView) convertView.findViewById(R.id.lblcliente);
            holder.lblDiasAtraso = (TextView) convertView.findViewById(R.id.lblDiasAtraso);
            holder.lblUltFecPago = (TextView) convertView.findViewById(R.id.lblUltFecPago);
            holder.lblDiasNoPago = (TextView) convertView.findViewById(R.id.lblDiasNoPago);
            holder.lblprestamo = (TextView) convertView.findViewById(R.id.lblprestamo);
            holder.lblAsesor = (TextView) convertView.findViewById(R.id.lblAsesor);
            holder.lblSaldo = (TextView) convertView.findViewById(R.id.lblSaldo);
            holder.lblcuotaspend = (TextView) convertView.findViewById(R.id.lblcuotaspend);


            convertView.setTag(holder);
        } else {
            holder = (ClsListadoSupervAdapter.ViewHolder) convertView.getTag();
        }

        holder.lblcredito.setText("Credito: " + searchArrayList.get(position).GetCodCred());
        holder.lblcliente.setText("Cliente: " + searchArrayList.get(position).GetCliente());
        holder.lblDiasAtraso.setText("Dias de Atraso: " + searchArrayList.get(position).GetDiasAtraso());
        holder.lblUltFecPago.setText("Fecha de Ultimo Pago: " + searchArrayList.get(position).GetUltFechaPago());
        holder.lblDiasNoPago.setText("Dias de NO Pago: " + searchArrayList.get(position).GetDiasNoPago());
        holder.lblprestamo.setText("Prestamo: " + searchArrayList.get(position).GetPrestamo());
        holder.lblAsesor.setText("Asesor Asignado : " + searchArrayList.get(position).GetAsesor());
        holder.lblSaldo.setText("Saldo Cartera: " + searchArrayList.get(position).GetSaldoCartera());
        holder.lblcuotaspend.setText("Cuotas Pendientes: " + searchArrayList.get(position).GetCuotasPend());


        try{


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


        return convertView;
    }


}
