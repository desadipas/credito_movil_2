package com.example.nsilva.miapp1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

/**
 * Created by nsilva on 19/04/2018.
 */

public class clsProspectoAdapter extends BaseAdapter {


    private static ArrayList<clsProspecto> searchArrayList;
    private LayoutInflater mInflater;

    static class ViewHolder {
        TextView txtDNI;
        TextView txtNomApe;
        TextView txtMontoSol;
        TextView txtCuotasSol;
        TextView  TxtMontoCuota;
        TextView  TxtZonas;
        TextView  TxtDirecc;
        TextView  TxtRefer;
        TextView  txtCelu;
        TextView txtAsesor;
    }

    public clsProspectoAdapter(Context context, ArrayList<clsProspecto> results) {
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
        clsProspectoAdapter.ViewHolder holder;
        if (convertView == null) {
            convertView = mInflater.inflate(R.layout.prospectocliente, null);
            holder = new clsProspectoAdapter.ViewHolder();
            holder.txtDNI = (TextView) convertView.findViewById(R.id.txtDNINomApe);
            holder.txtNomApe = (TextView) convertView.findViewById(R.id.txtNomApe);
            holder.txtMontoSol = (TextView) convertView.findViewById(R.id.txtMontoSol);
            holder.txtCuotasSol = (TextView) convertView.findViewById(R.id.txtCuotasSol);
            holder.TxtMontoCuota = (TextView) convertView.findViewById(R.id.txtfecUltPago);
            holder.TxtZonas = (TextView) convertView.findViewById(R.id.TxtZonas);
            holder.TxtDirecc = (TextView) convertView.findViewById(R.id.TxtDirecc);
            holder.TxtRefer = (TextView) convertView.findViewById(R.id.TxtRefer);
            holder.txtCelu = (TextView) convertView.findViewById(R.id.txtCelu);
            holder.txtAsesor=(TextView) convertView.findViewById(R.id.txtAsesor);

            convertView.setTag(holder);
        } else {
            holder = (clsProspectoAdapter.ViewHolder) convertView.getTag();
        }

        holder.txtDNI.setText("DNI : " + searchArrayList.get(position).GetDNI());
        holder.txtNomApe.setText(searchArrayList.get(position).GetNomApe());
        holder.txtMontoSol.setText("Monto Solicitado : " + searchArrayList.get(position).GetMonto());
        holder.txtCuotasSol.setText("Cuotas Solicitadas : " + searchArrayList.get(position).GetCuotas());
        holder.TxtMontoCuota.setText("Monto de Cuota : " + searchArrayList.get(position).GetCuota());
        holder.TxtZonas.setText("Zona : " + searchArrayList.get(position).GetZona());
        holder.TxtDirecc.setText("Direccion : " + searchArrayList.get(position).GetDirNeg());
        holder.TxtRefer.setText("Referencia : " + searchArrayList.get(position).GetReferencia());
        holder.txtCelu.setText("Celular : " + searchArrayList.get(position).GetCelular());
        holder.txtAsesor.setText("Asesor Asignado : " + searchArrayList.get(position).GetAsesor());


        return convertView;
    }



}
