package com.example.nsilva.miapp1;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nsilva.miapp1.entidad.dProductosServ;

import java.util.ArrayList;

public class clsAdapterListaProductoServ extends RecyclerView.Adapter<clsAdapterListaProductoServ.ViewHolder> {
    Context context;
    RestService restService;
    inNegocio CC;
    outNegocio oNegResp;
    private ProgressDialog pd = null;


    private static ArrayList<dProductosServ> searchArrayList;

    static class ViewHolder extends RecyclerView.ViewHolder{

        TextView txtprodserv;
        TextView txtventadiabueno;
        TextView txtnumdiasbueno;
        TextView txtventanormal;
        TextView txtcomprasemana;
        ImageButton cmdElimina;

        public ViewHolder(View v) {
            super(v);
            txtprodserv = (TextView) v.findViewById(R.id.txtprodserv );
            txtventadiabueno = (TextView) v.findViewById(R.id.txtventadiabueno);
            txtnumdiasbueno = (TextView) v.findViewById(R.id.txtnumdiasbueno);
            txtventanormal = (TextView) v.findViewById(R.id.txtventanormal);
            txtcomprasemana = (TextView) v.findViewById(R.id.txtcomprasemana);
            cmdElimina = (ImageButton) v.findViewById(R.id.cmdElimina);

        }

    }


    public clsAdapterListaProductoServ(ArrayList<dProductosServ> results) {
        searchArrayList = results;


    }


    @Override
    public clsAdapterListaProductoServ.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.lytproductosserv, parent, false);
        clsAdapterListaProductoServ.ViewHolder viewHolder = new clsAdapterListaProductoServ.ViewHolder(v);
        context=v.getContext();
        return viewHolder;
    }

    public void EliminarItem(int nPos){


    }

    @Override
    public void onBindViewHolder(clsAdapterListaProductoServ.ViewHolder holder, final int position) {

        holder.txtprodserv.setText(searchArrayList.get(position).cDescripcion);
        holder.txtventadiabueno.setText(String.valueOf(searchArrayList.get(position).nMontoDiaBueno));
        holder.txtnumdiasbueno.setText(String.valueOf(searchArrayList.get(position).nNumDiasBuenos));
        holder.txtventanormal.setText(String.valueOf(searchArrayList.get(position).nMontoDiaNormal));
        holder.txtcomprasemana.setText(String.valueOf(searchArrayList.get(position).nComprasSemanal));

        holder.cmdElimina.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int i;
                i=position;

                AlertDialog.Builder builder = new AlertDialog.Builder(view.getContext());
                builder
                        .setTitle("Atencion!!!")
                        .setMessage("Se va a Eliminar el Producto/Servicio " + searchArrayList.get(position).cDescripcion  + ", Desea Continuar?")
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .setPositiveButton("SI", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {

                                searchArrayList.remove(position);
                                notifyItemRemoved(position);

                            }
                        })
                        .setNegativeButton("No", null)						//Do nothing on no
                        .show();

            }
        });


    }

    @Override
    public int getItemCount() {
        return searchArrayList.size();
    }


}
