package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

public class clsAdapterListaGruposPorAprobarItems extends RecyclerView.Adapter<clsAdapterListaGruposPorAprobarItems.ViewHolder> {


    Context context;
    private ProgressDialog pd = null;
    public ClaseGlobal G;

    private static ArrayList<clsGrupoComunalSocio> searchArrayList;


    static class ViewHolder extends RecyclerView.ViewHolder{

        TextView lblcliente;
        TextView lblcredito;
        TextView lblcargo;
        TextView lblprestamo;

        public ViewHolder(View v) {
            super(v);
            lblcliente = (TextView) v.findViewById(R.id.lblcliente );
            lblcredito = (TextView) v.findViewById(R.id.lblcredito);
            lblcargo = (TextView) v.findViewById(R.id.lblcargo);
            lblprestamo = (TextView) v.findViewById(R.id.lblprestamo);

        }

    }


    public clsAdapterListaGruposPorAprobarItems(ArrayList<clsGrupoComunalSocio> results, ClaseGlobal pGlobal) {
        G=pGlobal;
        searchArrayList = results;

    }


    @Override
    public clsAdapterListaGruposPorAprobarItems.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.lytadapterbandejaaprobaciongrupalitem, parent, false);
        context=v.getContext();
        clsAdapterListaGruposPorAprobarItems.ViewHolder viewHolder = new clsAdapterListaGruposPorAprobarItems.ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(clsAdapterListaGruposPorAprobarItems.ViewHolder holder, final int position) {

        holder.lblcliente.setText(searchArrayList.get(position).cNombres + " " + searchArrayList.get(position).cApellidos);
        holder.lblcredito.setText("Credito: " + String.valueOf( searchArrayList.get(position).nCodAge) + "-" + String.valueOf( searchArrayList.get(position).nCodCred));
        holder.lblcargo.setText("Cargo: " + searchArrayList.get(position).cEstado);
        holder.lblprestamo.setText("Prestamo: " + String.valueOf( searchArrayList.get(position).nMontoPrestamo));
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                int i;
                i=position;

                if (searchArrayList.get(position).nCodEstado==3){
                    Toast.makeText(view.getContext(), "El Credito ya está Rechazado", Toast.LENGTH_LONG).show();
                }else{

                    Intent intent = new Intent(view.getContext(), RegistraAprobacion.class);
                    intent.putExtra("DatosGloables", G);
                    intent.putExtra("sDNI", searchArrayList.get(position).cDNI.trim());
                    view.getContext().startActivity(intent);

                }


            }
        });

    }

    @Override
    public int getItemCount() {
        return searchArrayList.size();
    }




}
