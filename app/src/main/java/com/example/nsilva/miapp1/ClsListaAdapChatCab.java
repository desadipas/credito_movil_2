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

/**
 * Created by nsilva on 26/03/2018.
 */

public class ClsListaAdapChatCab extends BaseAdapter {

    private static ArrayList<ClsCabChat> searchArrayList;
    private LayoutInflater mInflater;

    static class ViewHolder {
        TextView txtFecha;
        TextView txtNomCli;
        TextView txtnummsj;
    }

    public ClsListaAdapChatCab(Context context, ArrayList<ClsCabChat> results) {
        searchArrayList = results;
        mInflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return searchArrayList.size();
    }

    @Override
    public Object getItem(int position) {
        return searchArrayList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ClsListaAdapChatCab.ViewHolder holder;
        if (convertView == null) {
            convertView = mInflater.inflate(R.layout.chatcabcliente, null);
            holder = new ClsListaAdapChatCab.ViewHolder();
            holder.txtFecha = (TextView) convertView.findViewById(R.id.txtFecha);
            holder.txtNomCli = (TextView) convertView.findViewById(R.id.txtNomCli);
            holder.txtnummsj = (TextView) convertView.findViewById(R.id.txtnummsj);

            convertView.setTag(holder);
        } else {
            holder = (ClsListaAdapChatCab.ViewHolder) convertView.getTag();
        }

        holder.txtFecha.setText(searchArrayList.get(position).GetFecha());
        holder.txtNomCli.setText(searchArrayList.get(position).GetNomCliente());
        holder.txtnummsj.setText(searchArrayList.get(position).GetNumMsj());

        try{


            if  (searchArrayList.get(position).GetEntNumMsj()>0 ){
                convertView.setBackgroundColor(Color.parseColor("#ff00ff00"));
            }
            else{
                convertView.setBackgroundColor(Color.parseColor("#ffffffff"));
            }


        } catch (Exception e) {
            Log.e("ERROR", e.getMessage());
        }


        return convertView;
    }
}
