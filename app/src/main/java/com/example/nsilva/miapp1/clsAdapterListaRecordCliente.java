package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import java.util.ArrayList;

public class clsAdapterListaRecordCliente extends RecyclerView.Adapter<clsAdapterListaRecordCliente.ViewHolder>  {

    Context context;
    private ProgressDialog pd = null;
    public ClaseGlobal G;

    private static ArrayList<clsRecord> searchArrayList;


    static class ViewHolder extends RecyclerView.ViewHolder{

        TextView lblcredito;
        TextView lblcuotas;
        TextView lbldiasatraso;
        TextView lbldiasatrasopromedio;
        TextView lblestado;
        TextView lblpagosrealizados;
        TextView lblpagosconatraso;
        TextView lblprestamo;
        TextView lblmontocuota;

        public ViewHolder(View v) {
            super(v);
            lblcredito = (TextView) v.findViewById(R.id.lblcredito );
            lblcuotas = (TextView) v.findViewById(R.id.lblcuotas);
            lbldiasatraso = (TextView) v.findViewById(R.id.lbldiasatraso);
            lbldiasatrasopromedio = (TextView) v.findViewById(R.id.lbldiasatrasopromedio);
            lblestado = (TextView) v.findViewById(R.id.lblestado);
            lblpagosrealizados = (TextView) v.findViewById(R.id.lblpagosrealizados);
            lblpagosconatraso = (TextView) v.findViewById(R.id.lblpagosconatraso);
            lblprestamo = (TextView) v.findViewById(R.id.lblprestamo);
            lblmontocuota = (TextView) v.findViewById(R.id.lblmontocuota);

        }

    }


    public clsAdapterListaRecordCliente(ArrayList<clsRecord> results) {

        searchArrayList = results;

    }


    @Override
    public clsAdapterListaRecordCliente.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.lytrecordcliente, parent, false);
        context=v.getContext();
        clsAdapterListaRecordCliente.ViewHolder viewHolder = new clsAdapterListaRecordCliente.ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(clsAdapterListaRecordCliente.ViewHolder holder, final int position) {

        holder.lblcredito.setText( "Credito : " + String.valueOf( searchArrayList.get(position).nCodAge) + "-" + String.valueOf( searchArrayList.get(position).ncodcred));
        holder.lblcuotas.setText("Cuotas : " + String.valueOf( searchArrayList.get(position).nCuotas));
        holder.lbldiasatraso.setText("Dias Atraso: " + String.valueOf( searchArrayList.get(position).nDiasAtraso));

        holder.lbldiasatrasopromedio.setText("Atraso Promedio: "+ String.valueOf( searchArrayList.get(position).nDiasAtrasoPromedio));
        holder.lblestado.setText("Estado : " +  searchArrayList.get(position).cEstado);
        holder.lblpagosrealizados.setText("Pagos Realizados: " + String.valueOf( searchArrayList.get(position).nNumPagos));

        holder.lblpagosconatraso.setText("Pagos con Atraso: "+ String.valueOf( searchArrayList.get(position).nNumPagosConAtraso));
        holder.lblprestamo.setText("Prestamo : " + String.valueOf( searchArrayList.get(position).nPrestamo));
        holder.lblmontocuota.setText("Monto de Cuota : " + String.valueOf( searchArrayList.get(position).nMontoCuota));


    }

    @Override
    public int getItemCount() {
        return searchArrayList.size();
    }




}
