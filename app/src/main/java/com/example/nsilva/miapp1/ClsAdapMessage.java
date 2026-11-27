package com.example.nsilva.miapp1;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

/**
 * Created by nsilva on 27/03/2018.
 */

public class ClsAdapMessage extends BaseAdapter {

    private static ArrayList<ClsMessage> searchArrayList;
    private LayoutInflater mInflater;

    static class ViewHolder {
        TextView message_text;
        TextView message_time;
        TextView message_user;
    }

    public ClsAdapMessage(Context context, ArrayList<ClsMessage> results) {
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


    public static boolean isNumeric(String str)
    {
        try
        {
            double d = Double.parseDouble(str);
        }
        catch(NumberFormatException nfe)
        {
            return false;
        }
        return true;
    }


    @SuppressLint("WrongConstant")
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = mInflater.inflate(R.layout.message, null);
            holder = new ViewHolder();
            //holder.message_time = "";
            holder.message_text = (TextView) convertView.findViewById(R.id.message_text);
            holder.message_user = (TextView) convertView.findViewById(R.id.message_user);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.message_user.setText(searchArrayList.get(position).GetNombreCliente());
        holder.message_text.setText(searchArrayList.get(position).GetMensaje());

        if (isNumeric(searchArrayList.get(position).GetUsuario().toString())){
            holder.message_text.setTextColor(Color.BLUE);
            holder.message_user.setTextColor(Color.BLUE);

        }else{
            holder.message_text.setTextColor(Color.BLACK);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
                holder.message_text.setTextAlignment(Gravity.RIGHT);
            }
            holder.message_user.setTextColor(Color.BLACK);
            holder.message_user.setText("YO");
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
                holder.message_user.setTextAlignment(Gravity.RIGHT);
            }
        }

        return convertView;
    }
}
