package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class clsadapterkardex extends RecyclerView.Adapter<clsadapterkardex.ViewHolder> {

    Context context;
    private ProgressDialog pd = null;
    public ClaseGlobal G;

    private static ArrayList<clsPagos> searchArrayList;


    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView lblcredito;
        TextView lbldiasatraso;
        TextView lblmontopagado;
        TextView lblcapital;
        TextView lblinteres;
        TextView lblgasto;
        TextView lbligv;
        TextView lblfecpago;
        TextView lblsusu;
        TextView lbloperacion;

        public ViewHolder(View v) {
            super(v);
            lblcredito = (TextView) v.findViewById(R.id.lblcredito);
            lbldiasatraso = (TextView) v.findViewById(R.id.lbldiasatraso);
            lblmontopagado = (TextView) v.findViewById(R.id.lblmontopagado);
            lblcapital = (TextView) v.findViewById(R.id.lblcapital);
            lblinteres = (TextView) v.findViewById(R.id.lblinteres);
            lblgasto = (TextView) v.findViewById(R.id.lblgasto);
            lbligv = (TextView) v.findViewById(R.id.lbligv);
            lblfecpago = (TextView) v.findViewById(R.id.lblfecpago);
            lblsusu = (TextView) v.findViewById(R.id.lblsusu);
            lbloperacion = (TextView) v.findViewById(R.id.lbloperacion);

        }

    }


    public clsadapterkardex(ArrayList<clsPagos> results) {

        searchArrayList = results;

    }


    @Override
    public clsadapterkardex.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.lytkardex, parent, false);
        context = v.getContext();
        clsadapterkardex.ViewHolder viewHolder = new clsadapterkardex.ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(clsadapterkardex.ViewHolder holder, final int position) {

        holder.lblcredito.setText("Credito: " + String.valueOf(searchArrayList.get(position).nCodAge) + "-" + String.valueOf(searchArrayList.get(position).nCodCred));
        holder.lbldiasatraso.setText("Dias de Atraso: " + String.valueOf(searchArrayList.get(position).nDiasAtraso));

        holder.lblmontopagado.setText("Monto de Pago: " + String.valueOf(searchArrayList.get(position).nMontoPago));
        holder.lblcapital.setText("Capital : " + String.valueOf(searchArrayList.get(position).nCapital));
        holder.lblinteres.setText("Interes : " + String.valueOf(searchArrayList.get(position).nInteres));
        holder.lblgasto.setText("Gasto : " + String.valueOf(searchArrayList.get(position).nGasto));
        holder.lbligv.setText("Igv : " + String.valueOf(searchArrayList.get(position).nIgv));

        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm");
        Date date = searchArrayList.get(position).dFecha;
        String dateTime = dateFormat.format(date);

        holder.lblfecpago.setText("Fecha de Pago: " + dateTime);

        holder.lblsusu.setText("Usuario : " + String.valueOf(searchArrayList.get(position).cUser));
        holder.lbloperacion.setText("Operacion : " + String.valueOf(searchArrayList.get(position).cNomOpe));

    }

    @Override
    public int getItemCount() {
        return searchArrayList.size();
    }


}
