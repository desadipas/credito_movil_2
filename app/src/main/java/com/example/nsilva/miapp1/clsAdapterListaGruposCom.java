package com.example.nsilva.miapp1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;


public class clsAdapterListaGruposCom extends BaseAdapter {

    private static ArrayList<clsGrupoComunal> searchArrayList;
    private LayoutInflater mInflater;

    static class ViewHolder {
        TextView txtNomGrupo;
        TextView txtEstado;
        TextView txtFecVenc;
        TextView txtDiasAtraso;
        TextView txtanalista;
    }

    public clsAdapterListaGruposCom(Context context, ArrayList<clsGrupoComunal> results) {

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
        clsAdapterListaGruposCom.ViewHolder holder;
        if (convertView == null) {
            convertView = mInflater.inflate(R.layout.lytgrupocomunal, null);
            holder = new clsAdapterListaGruposCom.ViewHolder();
            holder.txtNomGrupo = (TextView) convertView.findViewById(R.id.txtNomGrupo );
            holder.txtEstado = (TextView) convertView.findViewById(R.id.txtEstado);
            holder.txtFecVenc = (TextView) convertView.findViewById(R.id.txtCargo);
            holder.txtDiasAtraso = (TextView) convertView.findViewById(R.id.txtDiasAtraso);
            holder.txtanalista = (TextView) convertView.findViewById(R.id.txtanalista);

            convertView.setTag(holder);
        } else {
            holder = (clsAdapterListaGruposCom.ViewHolder) convertView.getTag();
        }


        holder.txtNomGrupo.setText(searchArrayList.get(position).cNombre);
        holder.txtEstado.setText("Estado : " + String.valueOf(searchArrayList.get(position).cNomEstado));

        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
        Date date = searchArrayList.get(position).dFecVenc;
        String dateTime = dateFormat.format(date);


        holder.txtFecVenc.setText("Vencimiento : " + dateTime);
        holder.txtDiasAtraso.setText("Dias de Atraso: " + String.valueOf(searchArrayList.get(position).nDiasAtraso));
        holder.txtanalista.setText("Asesor : " + searchArrayList.get(position).sCodUsuCob);


        return convertView;
    }


}
