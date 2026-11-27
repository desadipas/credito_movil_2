package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.AsyncTask;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import java.util.ArrayList;

public class clsAdapterListaGruposPorPagar  extends RecyclerView.Adapter<clsAdapterListaGruposPorPagar.ViewHolder> {

    Context context;
    public ProgressDialog pd = null;
    public ClaseGlobal G;
    private static ArrayList<clsGrupoComunal> searchArrayList;
    public TaskProgressBar MyProg;
    public  clsGrupoComunal GCLote;
    public  int nPosicion;


    static class ViewHolder extends RecyclerView.ViewHolder{

        TextView lblnombregrupo;
        TextView lblMontoPago;
        TextView lblfecvenc;
        TextView lbldiasatraso;
        TextView lblnumsocios;
        TextView lblAsesor;

        public ViewHolder(View v) {
            super(v);
            lblnombregrupo = (TextView) v.findViewById(R.id.lblnombregrupo );
            lblMontoPago = (TextView) v.findViewById(R.id.lblMontoPago);
            lblfecvenc = (TextView) v.findViewById(R.id.lblfecvenc);
            lbldiasatraso = (TextView) v.findViewById(R.id.lbldiasatraso);
            lblnumsocios = (TextView) v.findViewById(R.id.lblnumsocios);
            lblAsesor = (TextView) v.findViewById(R.id.lblAsesor);

        }

    }


    public clsAdapterListaGruposPorPagar(ArrayList<clsGrupoComunal> results, ClaseGlobal pGlobal) {
        G=pGlobal;
        searchArrayList = results;

    }


    @Override
    public clsAdapterListaGruposPorPagar.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.lytpagogrupal, parent, false);
        context=v.getContext();
        clsAdapterListaGruposPorPagar.ViewHolder viewHolder = new clsAdapterListaGruposPorPagar.ViewHolder(v);
        return viewHolder;
    }


    @Override
    public void onBindViewHolder(clsAdapterListaGruposPorPagar.ViewHolder holder, final int position) {

        holder.lblnombregrupo.setText( searchArrayList.get(position).cNombre);
        holder.lblMontoPago.setText("Monto : " + String.valueOf(searchArrayList.get(position).ListaSocios.size()));
        holder.lblfecvenc.setText("Vencimiento : " + searchArrayList.get(position).dFecVenc);
        holder.lbldiasatraso.setText("Dias Atraso: " + searchArrayList.get(position).nDiasAtraso);
        holder.lblnumsocios.setText("Numero Socios: " + searchArrayList.get(position).nNumSocios);
        holder.lblAsesor.setText("Asesor: " + searchArrayList.get(position).sCodUsuCob);


    }

    @Override
    public int getItemCount() {
        return searchArrayList.size();
    }


    private  class  TaskProgressBar extends AsyncTask<String, Integer, String> {

        @Override
        protected String doInBackground(String... strings) {



            return null;
        }

        @Override
        protected void onPreExecute(){


        }

        @Override
        protected void onPostExecute(String result) {


        }

        @Override
        protected void onProgressUpdate(Integer... values) {

        }

    }


}
