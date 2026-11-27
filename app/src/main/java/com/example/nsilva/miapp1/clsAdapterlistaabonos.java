package com.example.nsilva.miapp1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

public class clsAdapterlistaabonos extends RecyclerView.Adapter<clsAdapterlistaabonos.ViewHolder>  {
    TextView txtTotal;
    TextView txtdisponible;
    Switch swabonacero;

    SimpleDateFormat df;

    private static ArrayList<dAbonoDesemb> searchArrayList;


    static class ViewHolder extends RecyclerView.ViewHolder{

        TextView txtagecred;
        TextView txtcliente;
        TextView txtprestamo;
        TextView txtdeudavig;
        TextView txtadepositar;
        CheckBox chkAbonar;

        public ViewHolder(View v) {
            super(v);
            txtagecred = (TextView) v.findViewById(R.id.txtagecred );
            txtcliente = (TextView) v.findViewById(R.id.txtcliente);
            txtdeudavig = (TextView) v.findViewById(R.id.txtdeudavig);
            txtadepositar = (TextView) v.findViewById(R.id.txtadepositar);
            txtprestamo = (TextView) v.findViewById(R.id.txtprestamo);
            chkAbonar = (CheckBox) v.findViewById(R.id.chkAbonar);

        }

    }


    public clsAdapterlistaabonos(ArrayList<dAbonoDesemb> results, TextView ptxtTotal, TextView ptxtsaldodisp, Switch pswabonarcero) {
        txtTotal=ptxtTotal;
        txtdisponible=ptxtsaldodisp;
        swabonacero=pswabonarcero;

        searchArrayList = results;

    }



    @Override
    public clsAdapterlistaabonos.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.lytlistaabonos, parent, false);
        clsAdapterlistaabonos.ViewHolder viewHolder = new clsAdapterlistaabonos.ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(clsAdapterlistaabonos.ViewHolder holder, final int position) {



        holder.txtagecred.setText(String.valueOf(searchArrayList.get(position).nCodAge) + "-" + String.valueOf(searchArrayList.get(position).nCodCred));
        holder.txtcliente.setText(searchArrayList.get(position).cCiente);
        holder.txtprestamo.setText(String.valueOf(searchArrayList.get(position).nPrestamo));
        holder.txtdeudavig.setText(String.valueOf(searchArrayList.get(position).nDeudaVigente));
        holder.txtadepositar.setText(String.valueOf(searchArrayList.get(position).nMontoNeto));
        holder.chkAbonar.setText("Para Abonar");
        holder.chkAbonar.setChecked(false);


        holder.chkAbonar.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton buttonView,boolean isChecked) {

                        if(isChecked){
                            searchArrayList.get(position).nAbonar=1;
                        }else{
                            searchArrayList.get(position).nAbonar=0;
                        }
                            int i;
                            Double nSuma;
                            nSuma=0.0;
                            for (i=0;i<=searchArrayList.size()-1;i++){
                                if (searchArrayList.get(i).nAbonar==1) {
                                    nSuma = nSuma + searchArrayList.get(i).nMontoNeto;
                                }
                            }

                            txtTotal.setText(String.valueOf(nSuma));
                            DecimalFormat D= new DecimalFormat("###,###.00");
                            try {
                                if(D.parse(txtdisponible.getText().toString().trim()).doubleValue()>= nSuma && nSuma>0.0 ){
                                    swabonacero.setChecked(true);
                                }else{
                                    swabonacero.setChecked(false);
                                }
                            } catch (ParseException e) {
                                e.printStackTrace();
                            }


                }
            }
        );

    }

    @Override
    public int getItemCount() {
        return searchArrayList.size();
    }



}

