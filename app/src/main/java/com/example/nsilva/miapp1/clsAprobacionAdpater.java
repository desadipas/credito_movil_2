package com.example.nsilva.miapp1;

import android.content.Context;
import android.graphics.Color;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.example.nsilva.miapp1.entidad.eAprobacion;

import java.text.SimpleDateFormat;
import java.util.List;

/**
 * Created by nsilva on 25/05/2018.
 */

public class clsAprobacionAdpater extends BaseAdapter {

    private static List<eAprobacion> searchArrayList;
    private LayoutInflater mInflater;

    static class ViewHolder {
        TextView txtcredito;
        TextView txtdoc;
        TextView txtcliente;
        TextView txtprestamo;
        TextView  txtestado;
        TextView  txtasesor;
        TextView  txtfecreg;
    }

    public clsAprobacionAdpater(Context context, List<eAprobacion> results) {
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
        clsAprobacionAdpater.ViewHolder holder;
        if (convertView == null) {
            convertView = mInflater.inflate(R.layout.lytaprobacion, null);
            holder = new clsAprobacionAdpater.ViewHolder();
            holder.txtcredito = (TextView) convertView.findViewById(R.id.txtcredito);
            holder.txtdoc = (TextView) convertView.findViewById(R.id.txtdoc);
            holder.txtcliente = (TextView) convertView.findViewById(R.id.txtcliente);
            holder.txtprestamo = (TextView) convertView.findViewById(R.id.txtprestamo);
            holder.txtestado = (TextView) convertView.findViewById(R.id.txtestado);
            holder.txtasesor = (TextView) convertView.findViewById(R.id.txtasesor);
            holder.txtfecreg = (TextView) convertView.findViewById(R.id.txtfecreg);


            convertView.setTag(holder);
        } else {
            holder = (clsAprobacionAdpater.ViewHolder) convertView.getTag();
        }

        holder.txtcredito.setText("Credito: " + String.valueOf(searchArrayList.get(position).ncodcred));
        holder.txtdoc.setText("DNI: " + searchArrayList.get(position).cDoc);
        holder.txtcliente.setText("Cliente: " + searchArrayList.get(position).cCliente);
        holder.txtprestamo.setText("Prestamo : " + String.valueOf(searchArrayList.get(position).nPrestamo));
        if(searchArrayList.get(position).nResultado!=0){
            if(searchArrayList.get(position).nResultado==1){
                holder.txtestado.setText("Estado: CREDITO APROBADO");
                holder.txtestado.setTextColor(Color.GREEN);
            }else{
                holder.txtestado.setText("Estado: CREDITO RECHAZADO");
                holder.txtestado.setTextColor(Color.RED);
            }
        }else{
            holder.txtestado.setText("Estado: " + searchArrayList.get(position).cTipoAprobacion);
        }
        holder.txtasesor.setText(searchArrayList.get(position).ccodusu);
        SimpleDateFormat F=new SimpleDateFormat("dd/MM/yyyy");
        holder.txtfecreg.setText(F.format(searchArrayList.get(position).dFecha));

        try{


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


        return convertView;
    }


}
