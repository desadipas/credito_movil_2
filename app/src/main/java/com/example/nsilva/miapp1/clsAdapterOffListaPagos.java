package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.dPagoCredito;
import com.example.nsilva.miapp1.entidad.eCatalogocodigos;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

public class clsAdapterOffListaPagos extends RecyclerView.Adapter<clsAdapterOffListaPagos.ViewHolder>  {

    Context context;
    private ProgressDialog pd = null;
    public ClaseGlobal G;
    SimpleDateFormat df;
    Double nLatitud;
    Double nLongitud;
    float nLatNeg;
    float nLongNeg;
    Double  nLatNeg_2;
    Double nLongNeg_2;
    int nIDGrupo;

    private static ArrayList<dPagoCredito> searchArrayList;


    static class ViewHolder extends RecyclerView.ViewHolder{

        TextView TxtFechaVencim;
        TextView TxtCliente;
        TextView txtfecUltPago;
        TextView lbldistancia;
        TextView txtaplicaampl;

        Button cmdirruta;

        public ViewHolder(View v) {
            super(v);
            TxtFechaVencim = (TextView) v.findViewById(R.id.TxtFechaVencim );
            TxtCliente = (TextView) v.findViewById(R.id.TxtCliente);
            txtfecUltPago = (TextView) v.findViewById(R.id.txtfecUltPago);
            lbldistancia= (TextView) v.findViewById(R.id.lbldistancia);
            txtaplicaampl=(TextView) v.findViewById(R.id.txtaplicaampl);
            cmdirruta=(Button) v.findViewById(R.id.cmdirruta);

        }

    }


    public clsAdapterOffListaPagos(ArrayList<dPagoCredito> results, Double pnLatitud, Double pnLongitud,ClaseGlobal pGlob, Context pcontext, int npIDGrupo) {

        searchArrayList = results;
        nLatitud=pnLatitud;
        nLongitud=pnLongitud;
        G=pGlob;
        context=pcontext;
        nIDGrupo=npIDGrupo;

    }

    public void LLamaPagoCredito(dPagoCredito credito){


            Intent intent = new Intent(context, PagoCredito.class);
            intent.putExtra("DatosGloables", G);
            intent.putExtra("credito", credito.nCodCred);
            intent.putExtra("nIDGrupo", nIDGrupo);

            context.startActivity(intent);

    }

    @Override
    public clsAdapterOffListaPagos.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.lytpagosoff, parent, false);
        context=v.getContext();
        clsAdapterOffListaPagos.ViewHolder viewHolder = new clsAdapterOffListaPagos.ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(clsAdapterOffListaPagos.ViewHolder holder, final int position) {
        df = new SimpleDateFormat("dd/MM/yyyy");

        Double Distancia;
        AppDatabas appDatabase;
        List<eCatalogocodigos> oListaCat;
        appDatabase = AppDatabas.getIntance(context);
        oListaCat=appDatabase.GetCatalogocodigosDAO().ListaValorCodigo(2029,String.valueOf(searchArrayList.get(position).nOrdenRuta).trim());

        holder.TxtFechaVencim.setText("Vencimiento : " + df.format(searchArrayList.get(position).getdFechaVenc()));
        holder.TxtCliente.setText(searchArrayList.get(position).getcNomcliente());
        holder.txtaplicaampl.setText(searchArrayList.get(position).sAmpliacion);
        df = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        holder.txtfecUltPago.setText("Ultimo Pago: " + df.format(searchArrayList.get(position).UltFecCob));


        nLatNeg=searchArrayList.get(position).nLatitud;
        nLongNeg=searchArrayList.get(position).nLongitud;
        nLatNeg_2=Double.valueOf( nLatNeg);
        nLongNeg_2=Double.valueOf( nLongNeg);

        Distancia=G.Distancia(nLatitud, nLongitud, nLatNeg_2,nLongNeg_2);
        DecimalFormat df = new DecimalFormat("#.##");

        holder.lbldistancia.setText("A " + df.format(Distancia) + " KM");

        holder.cmdirruta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                int i;
                i=position;

                nLatNeg=searchArrayList.get(position).nLatitud;
                nLongNeg=searchArrayList.get(position).nLongitud;
                nLatNeg_2=Double.valueOf( nLatNeg);
                nLongNeg_2=Double.valueOf( nLongNeg);


                LlamaRuta(nLatNeg_2,nLongNeg_2);



            }
        });

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                    int i;
                    i = position;

                    LLamaPagoCredito(searchArrayList.get(position));

            }
        });

    }

    @Override
    public int getItemCount() {
        return searchArrayList.size();
    }

    public void LlamaRuta(Double pnLatitud, Double pnLongitud){
        String sLatitudAct;
        String sLongitudAct;
        String sLatitud;
        String sLongitud;

        sLatitudAct=Double.toString(nLatitud);
        sLongitudAct=Double.toString(nLongitud);

        sLatitud=Double.toString(pnLatitud);
        sLongitud=Double.toString(pnLongitud);


        Intent intent = new Intent(android.content.Intent.ACTION_VIEW,
                Uri.parse("http://maps.google.com/maps?saddr="+sLatitudAct+","+sLongitudAct+"&daddr="+sLatitud+","+sLongitud));
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        intent.addCategory(Intent.CATEGORY_LAUNCHER );
        intent.setClassName("com.google.android.apps.maps", "com.google.android.maps.MapsActivity");
        context.startActivity(intent);

    }


}
