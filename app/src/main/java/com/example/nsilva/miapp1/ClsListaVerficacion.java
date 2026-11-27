package com.example.nsilva.miapp1;

/**
 * Created by nsilva on 17/12/2017.
 */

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


public class ClsListaVerficacion extends BaseAdapter  {

    private static ArrayList<Verificacion> searchArrayList;
    private LayoutInflater mInflater;

    static class ViewHolder {
        TextView TxtDNI;
        TextView txtCliente;
        TextView TxtPrestamo;
        TextView TxtVendedor;

    }

    public ClsListaVerficacion(Context context, ArrayList<Verificacion> results) {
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
        ClsListaVerficacion.ViewHolder holder;
        if (convertView == null) {
            convertView = mInflater.inflate(R.layout.lytverifica, null);
            holder = new ClsListaVerficacion.ViewHolder();
            holder.TxtDNI = (TextView) convertView.findViewById(R.id.TxtDNI);
            holder.txtCliente = (TextView) convertView.findViewById(R.id.TxtCliente);
            holder.TxtPrestamo = (TextView) convertView.findViewById(R.id.TxtPrestamo);
            holder.TxtVendedor = (TextView) convertView.findViewById(R.id.TxtVendedor);

            convertView.setTag(holder);
        } else {
            holder = (ClsListaVerficacion.ViewHolder) convertView.getTag();
        }

        holder.TxtDNI.setText("DNI: " + searchArrayList.get(position).GetDNI());
        holder.txtCliente.setText("Cliente: " + searchArrayList.get(position).GetCliente());
        holder.TxtPrestamo.setText("Cuota: " + searchArrayList.get(position).GetPrestamo());
        holder.TxtVendedor.setText("Credito: " + searchArrayList.get(position).GetVendedor());

        try{
            String sVerificado;

            sVerificado=searchArrayList.get(position).GetVerificado();

            if  (sVerificado.compareTo("NO")==0 ){
                convertView.setBackgroundColor(Color.parseColor("#ffffffff"));
            }
            else{

                convertView.setBackgroundColor(Color.parseColor("#ff00ff00"));
            }

        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }

        return convertView;
    }

}
