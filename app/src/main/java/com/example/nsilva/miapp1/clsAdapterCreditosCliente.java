package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;

public class clsAdapterCreditosCliente extends RecyclerView.Adapter<clsAdapterCreditosCliente.ViewHolder>  {

    Context context;
    private ProgressDialog pd = null;
    public ClaseGlobal G;

    private static ArrayList<clsRecord> searchArrayList;


    static class ViewHolder extends RecyclerView.ViewHolder{

        TextView lblcredito;
        TextView lblprestamo;
        TextView lbltasa;
        TextView lblcuotas;
        TextView lblMontocuota;
        TextView lblestado;
        TextView lbldiasatraso;
        TextView lblasesor;
        TextView lblnumpagos;
        TextView lblnumpagosconatraso;
        TextView lblatrasopromedio;

        TextView lblfecvig;
        TextView lblprod;
        TextView lblnomgrupo;

        Button cmdcalendario;
        Button cmdpagos;

        public ViewHolder(View v) {
            super(v);
            lblcredito = (TextView) v.findViewById(R.id.lblcredito );
            lblprestamo = (TextView) v.findViewById(R.id.lblprestamo);
            lbltasa = (TextView) v.findViewById(R.id.lbltasa);
            lblcuotas = (TextView) v.findViewById(R.id.lblcuotas);
            lblMontocuota = (TextView) v.findViewById(R.id.lblMontocuota);
            lblestado = (TextView) v.findViewById(R.id.lblestado);
            lbldiasatraso = (TextView) v.findViewById(R.id.lbldiasatraso);
            lblasesor = (TextView) v.findViewById(R.id.lblasesor);
            lblprestamo = (TextView) v.findViewById(R.id.lblprestamo);
            lblnumpagos = (TextView) v.findViewById(R.id.lblnumpagos);
            lblnumpagosconatraso = (TextView) v.findViewById(R.id.lblnumpagosconatraso);
            lblatrasopromedio = (TextView) v.findViewById(R.id.lblatrasopromedio);

            lblfecvig = (TextView) v.findViewById(R.id.lblfecvig);
            lblprod = (TextView) v.findViewById(R.id.lblprod);
            lblnomgrupo = (TextView) v.findViewById(R.id.lblnomgrupo);

            cmdcalendario = (Button) v.findViewById(R.id.cmdcalendario);
            cmdpagos = (Button) v.findViewById(R.id.cmdpagos);

        }

    }


    public clsAdapterCreditosCliente(ArrayList<clsRecord> results) {

        searchArrayList = results;

    }


    @Override
    public clsAdapterCreditosCliente.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.lytcreditos, parent, false);
        context=v.getContext();
        clsAdapterCreditosCliente.ViewHolder viewHolder = new clsAdapterCreditosCliente.ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(clsAdapterCreditosCliente.ViewHolder holder, final int position) {

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());

        holder.lblcredito.setText( "Credito: " + String.valueOf( searchArrayList.get(position).nCodAge) + "-" + String.valueOf( searchArrayList.get(position).ncodcred));
        holder.lblprestamo.setText("Prestamo: " + String.valueOf( searchArrayList.get(position).nPrestamo));
        holder.lbltasa.setText("Tasa: " + String.valueOf( searchArrayList.get(position).nTasacomp));

        holder.lblcuotas.setText("Cuotas: " + String.valueOf( searchArrayList.get(position).nCuotas));

        holder.lblMontocuota.setText("Monto de Cuota: "+ String.valueOf( searchArrayList.get(position).nMontoCuota));
        holder.lblestado.setText("Estado : " +  searchArrayList.get(position).cEstado);
        holder.lbldiasatraso.setText("Dias de Atraso: " + String.valueOf( searchArrayList.get(position).nDiasAtraso));

        holder.lblasesor.setText("Asesor: "+ searchArrayList.get(position).cAsesor);
        holder.lblnumpagos.setText("Numero de Pagos : " + String.valueOf( searchArrayList.get(position).nNumPagos));
        holder.lblnumpagosconatraso.setText("Numero de Pagos con Atraso: " + String.valueOf( searchArrayList.get(position).nNumPagosConAtraso));
        holder.lblatrasopromedio.setText("Atraso Promedio: " + String.valueOf( searchArrayList.get(position).nDiasAtrasoPromedio));

        holder.lblfecvig.setText("Vigencia: " + sdf.format( searchArrayList.get(position).dFecVig));
        holder.lblprod.setText("Producto: " + String.valueOf( searchArrayList.get(position).cNomProd).substring(0, Math.min(15, searchArrayList.get(position).cNomProd.length())));
        holder.lblnomgrupo.setText(String.valueOf( searchArrayList.get(position).cNomGrupo).substring(0, Math.min(15, searchArrayList.get(position).cNomGrupo.length())));



        holder.cmdcalendario.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                int i;
                i=position;

                Intent intent = new Intent(view.getContext(), consclientecalendario.class);
                intent.putExtra("DatosGloables", G);
                intent.putExtra("record", searchArrayList.get(position));
                view.getContext().startActivity(intent);



            }
        });

        holder.cmdpagos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                int i;
                i=position;

                Intent intent = new Intent(view.getContext(), conclientekardex.class);
                intent.putExtra("DatosGloables", G);
                intent.putExtra("record", searchArrayList.get(position));
                view.getContext().startActivity(intent);



            }
        });


    }

    @Override
    public int getItemCount() {
        return searchArrayList.size();
    }




}
