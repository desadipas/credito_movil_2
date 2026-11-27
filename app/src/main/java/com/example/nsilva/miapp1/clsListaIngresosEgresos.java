package com.example.nsilva.miapp1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class clsListaIngresosEgresos extends BaseAdapter {


    private static ArrayList<clsIngresoEgreso> searchArrayList;
    private LayoutInflater mInflater;

    static class ViewHolder {
        TextView txtoperacion;
        TextView txtmonto;
    }

    public clsListaIngresosEgresos(Context context, ArrayList<clsIngresoEgreso> results, String sTipoOper) {
        ArrayList<clsIngresoEgreso> lIngresosEgresosFiltro;
        int i;

        lIngresosEgresosFiltro=new ArrayList<clsIngresoEgreso>();

        for (i=0;i<=results.size()-1;i++){

            if(results.get(i).GetTipoOperacion().trim().compareTo(sTipoOper.trim())==0){
                lIngresosEgresosFiltro.add(results.get(i));
            }

        }

        searchArrayList = lIngresosEgresosFiltro;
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
        clsListaIngresosEgresos.ViewHolder holder;
        if (convertView == null) {
            convertView = mInflater.inflate(R.layout.lytingresosegresos, null);
            holder = new clsListaIngresosEgresos.ViewHolder();
            holder.txtoperacion = (TextView) convertView.findViewById(R.id.txtoperacion);
            holder.txtmonto = (TextView) convertView.findViewById(R.id.txtmonto);

            convertView.setTag(holder);
        } else {
            holder = (clsListaIngresosEgresos.ViewHolder) convertView.getTag();
        }

        holder.txtoperacion.setText(searchArrayList.get(position).GetOperacion());
        holder.txtmonto.setText(searchArrayList.get(position).GetMonto());


        return convertView;
    }

}
