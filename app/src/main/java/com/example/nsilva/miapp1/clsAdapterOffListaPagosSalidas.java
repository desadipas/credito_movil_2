package com.example.nsilva.miapp1;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.nsilva.miapp1.entidad.eKardexpago;

import java.text.SimpleDateFormat;
import java.util.List;

public class clsAdapterOffListaPagosSalidas extends RecyclerView.Adapter<clsAdapterOffListaPagosSalidas.ViewHolder> {

    Context context;
    SimpleDateFormat df;

    private static List<eKardexpago> searchArrayList;

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView lblfechapago;
        TextView lblcliente;
        TextView lblmontopago;
        TextView lblResultado;

        public ViewHolder(View v) {
            super(v);
            lblfechapago = (TextView) v.findViewById(R.id.lblfechapago);
            lblcliente = (TextView) v.findViewById(R.id.lblcliente);
            lblmontopago = (TextView) v.findViewById(R.id.lblmontocobrado);
            lblResultado = (TextView) v.findViewById(R.id.lblResultado);

        }

    }


    public clsAdapterOffListaPagosSalidas(List<eKardexpago> results) {

        searchArrayList = results;
    }


    @Override
    public clsAdapterOffListaPagosSalidas.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.lytkardexpago, parent, false);
        context = v.getContext();
        clsAdapterOffListaPagosSalidas.ViewHolder viewHolder = new clsAdapterOffListaPagosSalidas.ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(clsAdapterOffListaPagosSalidas.ViewHolder holder, final int position) {
        df=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        holder.lblfechapago.setText("Fecha Pago: " + df.format(searchArrayList.get(position).dFecha));
        holder.lblcliente.setText(searchArrayList.get(position).cCliente);
        holder.lblmontopago.setText("Monto: " + String.valueOf(searchArrayList.get(position).nMonto));
        holder.lblResultado.setText("Resultado: " + String.valueOf(searchArrayList.get(position).cResultado));

    }

    @Override
    public int getItemCount() {
        return searchArrayList.size();
    }



}