package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.nsilva.miapp1.entidad.eRecordcliente;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.List;

public class clsAdapterRecordClienteNuevo extends RecyclerView.Adapter<clsAdapterRecordClienteNuevo.ViewHolder>  {

    Context context;
    private ProgressDialog pd = null;
    public ClaseGlobal G;

    private static List<eRecordcliente> searchArrayList;

    static class ViewHolder extends RecyclerView.ViewHolder{

        TextView txtcredito;
        TextView txtdiasatraso;
        TextView txtestado;
        TextView txtdiasatrprom;
        TextView txtFevvig;
        TextView txtfecultpago;
        TextView txtprestamo;
        TextView txtmontocuota;
        TextView txtmontopagoprom;
        TextView txtTasaComp;
        TextView txtCuotasPag;
        TextView txtCuotasPend;

        public ViewHolder(View v) {
            super(v);
            txtcredito = (TextView) v.findViewById(R.id.txtcredito );
            txtdiasatraso = (TextView) v.findViewById(R.id.txtdiasatraso);
            txtestado = (TextView) v.findViewById(R.id.txtestado);
            txtdiasatrprom = (TextView) v.findViewById(R.id.txtdiasatrprom);
            txtFevvig = (TextView) v.findViewById(R.id.txtFevvig);
            txtfecultpago = (TextView) v.findViewById(R.id.txtfecultpago);
            txtprestamo = (TextView) v.findViewById(R.id.txtprestamo);
            txtmontocuota = (TextView) v.findViewById(R.id.txtmontocuota);
            txtmontopagoprom = (TextView) v.findViewById(R.id.txtmontopagoprom);
            txtTasaComp = (TextView) v.findViewById(R.id.txtTasaComp);
            txtCuotasPag = (TextView) v.findViewById(R.id.txtCuotasPag);
            txtCuotasPend = (TextView) v.findViewById(R.id.txtCuotasPend);

        }

    }

    public clsAdapterRecordClienteNuevo(List<eRecordcliente> results) {

        searchArrayList = results;

    }


    @Override
    public clsAdapterRecordClienteNuevo.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.lytrecordclientenuevo, parent, false);
        context=v.getContext();
        clsAdapterRecordClienteNuevo.ViewHolder viewHolder = new clsAdapterRecordClienteNuevo.ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(clsAdapterRecordClienteNuevo.ViewHolder holder, final int position) {

        holder.txtcredito.setText(String.valueOf(searchArrayList.get(position).ncodcred));
        holder.txtdiasatraso.setText(String.valueOf(searchArrayList.get(position).nDiasAtraso));
        holder.txtdiasatrprom.setText(String.valueOf(searchArrayList.get(position).nDiasAtrasoProm));
        holder.txtestado.setText(searchArrayList.get(position).cEstado);
        SimpleDateFormat F=new SimpleDateFormat("dd/MM/yyyy");
        holder.txtfecultpago.setText(F.format(searchArrayList.get(position).dFecUltPago));
        holder.txtFevvig.setText(F.format(searchArrayList.get(position).dFecVig));
        DecimalFormat D=new DecimalFormat("######,###.##");
        holder.txtmontocuota.setText(D.format(searchArrayList.get(position).nMontoCuota));
        holder.txtmontopagoprom.setText(D.format(searchArrayList.get(position).nMontoPagoPromedio));
        holder.txtprestamo.setText(D.format(searchArrayList.get(position).nPrestamo));
        if(searchArrayList.get(position).nTasaComp==null){
            searchArrayList.get(position).nTasaComp=0.0;
        }
        holder.txtTasaComp.setText(D.format(searchArrayList.get(position).nTasaComp));
        holder.txtCuotasPag.setText(String.valueOf(searchArrayList.get(position).nCuotasPag));
        holder.txtCuotasPend.setText(String.valueOf(searchArrayList.get(position).nCuotasPend));


    }

    @Override
    public int getItemCount() {
        return searchArrayList.size();
    }





}
