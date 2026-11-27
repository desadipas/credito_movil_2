package com.example.nsilva.miapp1.adaptador;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.entidad.clsArticuloTasacion;

import java.util.ArrayList;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class clsAdapterListaArticuloTasacion extends RecyclerView.Adapter<clsAdapterListaArticuloTasacion.ViewHolder>{

    private ArrayList<clsArticuloTasacion> mList;
    private OnEliminarArticulo onEliminarArticulo;

    public void setArticuloList( ArrayList<clsArticuloTasacion> mList) {
        this.mList = mList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_articulo, parent, false);
        ViewHolder viewHolder = new ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        clsArticuloTasacion refeDTO = mList.get(position);
        holder.bindData(refeDTO, position == mList.size() - 1, onEliminarArticulo);
    }

    @Override
    public int getItemCount() {
        return mList != null ? mList.size() : 0;
    }

    static class ViewHolder extends RecyclerView.ViewHolder{
        ImageButton cmddel;
        TextView tvFamilia;
        TextView tvMarca;
        TextView tvModelo;
        TextView tvMontoSol;
        public ViewHolder(@NonNull View v) {
            super(v);
            tvFamilia = v.findViewById(R.id.tvFamilia);
            cmddel =  v.findViewById(R.id.cmddel);
            tvMarca= v.findViewById(R.id.tvMarca);
            tvModelo= v.findViewById(R.id.tvModelo);
            tvMontoSol= v.findViewById(R.id.tvMontoSol);
        }

        void bindData(final clsArticuloTasacion clsArticuloTasacion, boolean isLast, final OnEliminarArticulo onEliminarArticulo) {
            //vDivider.setVisibility(isLast ? View.GONE : View.VISIBLE);
            //imgfoto.setImageBitmap(refeDTO.iFoto);
            tvFamilia.setText(clsArticuloTasacion.cArticuloNombre);
            tvMontoSol.setText( String.valueOf( clsArticuloTasacion.nMontoSolicitado ) );
            cmddel.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (onEliminarArticulo != null) {
                        onEliminarArticulo.onEliminarArticulo(clsArticuloTasacion);
                    }
                }
            });
        }
    }

    public interface OnEliminarArticulo {
        void onEliminarArticulo(clsArticuloTasacion oArticulo);
    }

    public void setOnEliminarArticulo(OnEliminarArticulo onEliminarArticulo) {
        this.onEliminarArticulo = onEliminarArticulo;
    }

}
