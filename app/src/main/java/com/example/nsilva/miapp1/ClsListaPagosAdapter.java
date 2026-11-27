package com.example.nsilva.miapp1;

import android.content.Context;
import android.graphics.Color;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

/**
 * Created by nsilva on 28/11/2017.
 */

public class ClsListaPagosAdapter extends BaseAdapter {


        private static ArrayList<Pagos> searchArrayList;
        private LayoutInflater mInflater;

        static class ViewHolder {
            TextView txtFecVen;
            TextView txtCliente;
            TextView txtMontoCuota;
            TextView txtCredito;
            TextView  txtPrestamo;
            TextView  txtAmpliacion;
            TextView  txtdistancia;
        }

        public ClsListaPagosAdapter(Context context, ArrayList<Pagos> results) {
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
        ViewHolder holder;
        if (convertView == null) {
            convertView = mInflater.inflate(R.layout.lytpagos, null);
            holder = new ViewHolder();
            holder.txtFecVen = (TextView) convertView.findViewById(R.id.TxtFechaVencim);
            holder.txtCliente = (TextView) convertView.findViewById(R.id.TxtCliente);
            holder.txtMontoCuota = (TextView) convertView.findViewById(R.id.txtfecUltPago);
            holder.txtCredito = (TextView) convertView.findViewById(R.id.TxtCredito);
            holder.txtPrestamo = (TextView) convertView.findViewById(R.id.TxtPrestamo);
            holder.txtAmpliacion = (TextView) convertView.findViewById(R.id.txtAmpliacion);
            holder.txtdistancia = (TextView) convertView.findViewById(R.id.txtdistancia);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.txtFecVen.setText("Vencimiento: " + searchArrayList.get(position).GetFecha());
        holder.txtCliente.setText("Cliente: " + searchArrayList.get(position).GetCliente());
        holder.txtMontoCuota.setText("Cuota: " + searchArrayList.get(position).GetMonto());
        holder.txtCredito.setText("Credito: " + searchArrayList.get(position).GetCredito());
        holder.txtPrestamo.setText("Prestamo: " + searchArrayList.get(position).GetPrestamo());
        holder.txtAmpliacion.setText(searchArrayList.get(position).GetAmpliacion());
        DecimalFormat D;
        D=new DecimalFormat("###,###.##");
        holder.txtdistancia.setText(D.format(searchArrayList.get(position).nDistancia) + " Km" + " Prestamo: " + searchArrayList.get(position).sPrestamo );

        try{
                SimpleDateFormat formatoDelTexto = new SimpleDateFormat("dd/MM/yyyy");
                Date dfecha = null;
                Date dFechaHoy=null;
                String sFechaHoy = formatoDelTexto.format(new Date());

                String sFecCob;

                sFecCob=searchArrayList.get(position).GetUltFecCob();
                try{
                    dfecha = formatoDelTexto.parse(sFecCob);
                    dFechaHoy=formatoDelTexto.parse(sFechaHoy);
                } catch (ParseException ex) {
                }


                if  (dfecha.before(dFechaHoy) ){
                    convertView.setBackgroundColor(Color.parseColor("#ffffffff"));
                }
                else{

                    convertView.setBackgroundColor(Color.parseColor("#ff00ff00"));
                }

                String sAmpliacion=searchArrayList.get(position).GetAmpliacion();
                if (sAmpliacion.substring(0,1).compareTo("S")==0 ){
                    convertView.setBackgroundColor(Color.parseColor("#ffff00"));
                }

        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


        return convertView;
    }

    
}
