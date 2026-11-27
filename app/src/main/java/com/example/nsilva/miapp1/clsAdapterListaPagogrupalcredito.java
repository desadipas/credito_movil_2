package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.ePagogrupalcabeceraDetalle;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.List;

public class clsAdapterListaPagogrupalcredito extends RecyclerView.Adapter<clsAdapterListaPagogrupalcredito.ViewHolder> {

    Context context;
    public ProgressDialog pd = null;
    public ClaseGlobal G;
    private static List<ePagogrupalcabeceraDetalle> searchArrayList;
    TextView lblmontoApagar;
    AppDatabas appDatabase;

    static class ViewHolder extends RecyclerView.ViewHolder{

        TextView lblcredito;
        TextView lbldni;
        TextView lblcliente;
        TextView lblmontocuota;
        TextView lblfecvenc;
        TextView lblcuotastotales;
        TextView lblcuotapendiente;
        EditText txtmontopago;
        Button cmdconfirmar;
        Button cmdnopagar;
        Button cmdmodificar;

        public ViewHolder(View v) {
            super(v);
            lblcredito = (TextView) v.findViewById(R.id.lblcredito );
            lbldni = (TextView) v.findViewById(R.id.lbldni);
            lblcliente = (TextView) v.findViewById(R.id.lblcliente);
            lblmontocuota = (TextView) v.findViewById(R.id.lblmontocuota);
            lblfecvenc = (TextView) v.findViewById(R.id.lblfecvenc);
            lblcuotastotales = (TextView) v.findViewById(R.id.lblcuotastotales);
            lblcuotapendiente = (TextView) v.findViewById(R.id.lblcuotapendiente);
            txtmontopago = (EditText) v.findViewById(R.id.txtmontopago);
            cmdconfirmar= (Button) v.findViewById(R.id.cmdconfirmar);
            cmdnopagar= (Button) v.findViewById(R.id.cmdnopagar);
            cmdmodificar= (Button) v.findViewById(R.id.cmdmodificar);

        }

    }

    public clsAdapterListaPagogrupalcredito(List<ePagogrupalcabeceraDetalle> results, ClaseGlobal pGlobal, TextView plblmontoApagar) {
        G=pGlobal;
        searchArrayList = results;
        lblmontoApagar=plblmontoApagar;

    }


    @Override
    public clsAdapterListaPagogrupalcredito.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.lytpagogrupalcredito, parent, false);
        context=v.getContext();
        clsAdapterListaPagogrupalcredito.ViewHolder viewHolder = new clsAdapterListaPagogrupalcredito.ViewHolder(v);
        return viewHolder;
    }


    @Override
    public void onBindViewHolder(final clsAdapterListaPagogrupalcredito.ViewHolder holder, final int position) {

        SimpleDateFormat F=new SimpleDateFormat("dd/MM/yyyy");

        holder.lblcredito.setText( String.valueOf(searchArrayList.get(position).nCodCred));
        holder.lbldni.setText( searchArrayList.get(position).cDoc);
        holder.lblcliente.setText(searchArrayList.get(position).cCliente);
        holder.lblmontocuota.setText(String.valueOf(searchArrayList.get(position).nMontoCuota));
        holder.lblfecvenc.setText(F.format(searchArrayList.get(position).dFecVenc));
        holder.lblcuotastotales.setText(String.valueOf(searchArrayList.get(position).nCuotas));
        holder.lblcuotapendiente.setText(String.valueOf(searchArrayList.get(position).nCuotapendiente));
        holder.txtmontopago.setText(String.valueOf(searchArrayList.get(position).nMontoPago));

        if(searchArrayList.get(position).nPagoConfirmado==1){
            holder.txtmontopago.setEnabled(false);
            holder.txtmontopago.setTextColor(Color.parseColor("#FF0000"));

        }


        holder.cmdconfirmar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if(!G.isNumeric(holder.txtmontopago.getText().toString())){
                    Toast.makeText(context,"Monto Invalido",Toast.LENGTH_SHORT).show();
                    return;
                }
                if(Double.parseDouble(holder.txtmontopago.getText().toString())<0){
                    Toast.makeText(context,"Monto Invalido",Toast.LENGTH_SHORT).show();
                    return;
                }
                holder.txtmontopago.setEnabled(false);
                holder.txtmontopago.setTextColor(Color.parseColor("#FF0000"));
                Double nMontoPago;
                nMontoPago=Double.parseDouble(holder.txtmontopago.getText().toString());
                appDatabase = AppDatabas.getIntance(context);
                appDatabase.GetPagogrupalcabeceraDetalleDAO().UpdateMontoAPagar(searchArrayList.get(position).nID, searchArrayList.get(position).nCodCred, nMontoPago);
                appDatabase.GetPagogrupalcabeceraDetalleDAO().UpdateConfirmarPago(searchArrayList.get(position).nID, searchArrayList.get(position).nCodCred, 1);
                searchArrayList.get(position).nMontoPago=nMontoPago;
                ActualizarPagoTotal(position);

            }
        });

        holder.cmdnopagar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                holder.txtmontopago.setEnabled(false);
                holder.txtmontopago.setText("0.00");
                holder.txtmontopago.setTextColor(Color.parseColor("#FF0000"));
                Double nMontoPago;
                nMontoPago=Double.parseDouble(holder.txtmontopago.getText().toString());
                appDatabase = AppDatabas.getIntance(context);
                appDatabase.GetPagogrupalcabeceraDetalleDAO().UpdateMontoAPagar(searchArrayList.get(position).nID, searchArrayList.get(position).nCodCred, nMontoPago);
                appDatabase.GetPagogrupalcabeceraDetalleDAO().UpdateConfirmarPago(searchArrayList.get(position).nID, searchArrayList.get(position).nCodCred, 1);
                searchArrayList.get(position).nMontoPago=nMontoPago;
                ActualizarPagoTotal(position);
            }
        });

        holder.cmdmodificar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                holder.txtmontopago.setEnabled(true);
                holder.txtmontopago.setText("");
                holder.txtmontopago.requestFocus();
                holder.txtmontopago.setSelection(0,holder.txtmontopago.getText().length());
                appDatabase = AppDatabas.getIntance(context);
                appDatabase.GetPagogrupalcabeceraDetalleDAO().UpdateConfirmarPago(searchArrayList.get(position).nID, searchArrayList.get(position).nCodCred, 0);

            }
        });

    }

    public void ActualizarPagoTotal(int position){
        int i;
        Double nSuma=0.00;
        List<ePagogrupalcabeceraDetalle> oListaGrupoCreditos;
        oListaGrupoCreditos = appDatabase.GetPagogrupalcabeceraDetalleDAO().ListaCreditos(searchArrayList.get(position).nID);
        for(i=0;i<=oListaGrupoCreditos.size()-1;i++){
            nSuma=nSuma+oListaGrupoCreditos.get(i).nMontoPago;
        }

        DecimalFormat DF=new DecimalFormat("###,###.##");
        lblmontoApagar.setText(DF.format(nSuma));

    }

    @Override
    public int getItemCount() {
        return searchArrayList.size();
    }

}
