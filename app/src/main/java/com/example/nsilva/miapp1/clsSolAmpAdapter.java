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
 * Created by nsilva on 22/05/2018.
 */

public class clsSolAmpAdapter extends BaseAdapter {

    private static ArrayList<clslytsolAmp> searchArrayList;
    private LayoutInflater mInflater;

    static class ViewHolder {
        TextView txtfecsol;
        TextView txtDoc;
        TextView txtPrestamo;
        TextView txtPlazo;
        TextView  txtAsesor;
        TextView  txtMovil;
    }

    public clsSolAmpAdapter(Context context, ArrayList<clslytsolAmp> results) {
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
        clsSolAmpAdapter.ViewHolder holder;
        if (convertView == null) {
            convertView = mInflater.inflate(R.layout.lytsolampl, null);
            holder = new clsSolAmpAdapter.ViewHolder();
            holder.txtfecsol = (TextView) convertView.findViewById(R.id.txtfecsol);
            holder.txtDoc = (TextView) convertView.findViewById(R.id.txtDoc);
            holder.txtPrestamo = (TextView) convertView.findViewById(R.id.txtSaldo);
            holder.txtPlazo = (TextView) convertView.findViewById(R.id.txtPlazo);
            holder.txtAsesor = (TextView) convertView.findViewById(R.id.txtAsesor);
            holder.txtMovil = (TextView) convertView.findViewById(R.id.txtMovil);

            convertView.setTag(holder);
        } else {
            holder = (clsSolAmpAdapter.ViewHolder) convertView.getTag();
        }

        holder.txtfecsol.setText("Vencimiento: " + searchArrayList.get(position).GetFechaSol());
        holder.txtDoc.setText("Cliente: " + searchArrayList.get(position).GetDoc());
        holder.txtPrestamo.setText("Cuota: " + searchArrayList.get(position).GetPrestamo());
        holder.txtPlazo.setText("Credito: " + searchArrayList.get(position).GetAsesor());
        holder.txtAsesor.setText("Prestamo: " + searchArrayList.get(position).GetPrestamo());
        holder.txtMovil.setText(searchArrayList.get(position).GetMovil());

        try{

        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


        return convertView;
    }


}
