package com.example.nsilva.miapp1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;


import java.util.ArrayList;
public class clsAdapterListaCuadreCaja extends BaseAdapter {


    private static ArrayList<CuadreCajaUsuario> searchArrayList;
    private LayoutInflater mInflater;
    public String sCodAge;

    static class ViewHolder {
        TextView txtUsuario;
        TextView txtDiferencia;
    }

    public clsAdapterListaCuadreCaja(Context context, ArrayList<CuadreCajaUsuario> results, String psCodAge) {
        ArrayList<CuadreCajaUsuario> lAgencias;
        lAgencias=new ArrayList<CuadreCajaUsuario>();
        int i;


        for (i=0;i<=results.size()-1;i++){
            //Si es la agencia que se esta filtrando agregar al nuevo array
            if (String.valueOf(results.get(i).nCodAge).trim().compareTo(psCodAge.trim())==0){
                lAgencias.add(results.get(i));
            }
        }

        searchArrayList = lAgencias;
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
        clsAdapterListaCuadreCaja.ViewHolder holder;
        if (convertView == null) {
            convertView = mInflater.inflate(R.layout.lytlistacuadrecaja, null);
            holder = new clsAdapterListaCuadreCaja.ViewHolder();
            holder.txtUsuario = (TextView) convertView.findViewById(R.id.txtUsuario );
            holder.txtDiferencia = (TextView) convertView.findViewById(R.id.txtDiferencia);

            convertView.setTag(holder);
        } else {
            holder = (clsAdapterListaCuadreCaja.ViewHolder) convertView.getTag();
        }


            holder.txtUsuario.setText(searchArrayList.get(position).cCodUsu);
            holder.txtDiferencia.setText(String.valueOf(searchArrayList.get(position).nDiferencia));



        return convertView;
    }


}
