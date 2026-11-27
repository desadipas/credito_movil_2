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

public class clsAdapterCalendario extends RecyclerView.Adapter<clsAdapterCalendario.ViewHolder> {

    Context context;
    private ProgressDialog pd = null;
    public ClaseGlobal G;

    private static ArrayList<clsCalendario> searchArrayList;


    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView lblcredito;
        TextView lblnumcuota;
        TextView lbldiasatraso;
        TextView lblmontpago;
        TextView lblmontopendiente;
        TextView lblfecvenc;
        TextView lblfecpago;
        TextView lblestado;

        public ViewHolder(View v) {
            super(v);
            lblcredito = (TextView) v.findViewById(R.id.lblcredito);
            lblnumcuota = (TextView) v.findViewById(R.id.lblnumcuota);
            lblestado = (TextView) v.findViewById(R.id.lblestado);
            lbldiasatraso = (TextView) v.findViewById(R.id.lbldiasatraso);
            lblmontpago = (TextView) v.findViewById(R.id.lblmontpago);
            lblmontopendiente = (TextView) v.findViewById(R.id.lblmontopendiente);
            lblfecvenc = (TextView) v.findViewById(R.id.lblfecvenc);
            lblfecpago = (TextView) v.findViewById(R.id.lblfecpago);

        }

    }


    public clsAdapterCalendario(ArrayList<clsCalendario> results) {

        searchArrayList = results;

    }


    @Override
    public clsAdapterCalendario.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.lytcalendario, parent, false);
        context = v.getContext();
        clsAdapterCalendario.ViewHolder viewHolder = new clsAdapterCalendario.ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(clsAdapterCalendario.ViewHolder holder, final int position) {

        holder.lblcredito.setText("Credito: " + String.valueOf(searchArrayList.get(position).nCodAge) + "-" + String.valueOf(searchArrayList.get(position).nCodCred));
        holder.lblnumcuota.setText("Numero de Cuota: " + String.valueOf(searchArrayList.get(position).nNroCuota));
        holder.lbldiasatraso.setText("Dias de Atraso: " + String.valueOf(searchArrayList.get(position).nDiasAtraso));

        holder.lblmontpago.setText("Monto de Pago: " + String.valueOf(searchArrayList.get(position).nMontoPago));
        holder.lblestado.setText("Estado : " + searchArrayList.get(position).cEstado);
        holder.lblmontopendiente.setText("Monto Pendiente: " + String.valueOf(searchArrayList.get(position).nMontoPagoPendiente));

        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
        Date date = searchArrayList.get(position).dFechaVenc;
        String dateTime = dateFormat.format(date);

        holder.lblfecvenc.setText("Fecha de Vencimiento: " + dateTime);

        if (searchArrayList.get(position).dFechaPago!=null){
            dateFormat = new SimpleDateFormat("dd-MM-yyyy");
            date = searchArrayList.get(position).dFechaPago;
            dateTime = dateFormat.format(date);

            holder.lblfecpago.setText("Fecha de Pago : " + dateTime);

        }else{
            holder.lblfecpago.setText("Fecha de Pago : No ha pagado" );
        }


    }

    @Override
    public int getItemCount() {
        return searchArrayList.size();
    }

}
