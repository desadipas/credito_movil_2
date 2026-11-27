package com.example.nsilva.miapp1.adaptador;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.entidad.clsTasaPreferencial;

import java.util.List;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class clsAdapterSolicitudTasaPreferencial extends RecyclerView.Adapter<clsAdapterSolicitudTasaPreferencial.ViewHolder> {

    private List<clsTasaPreferencial> mList;
    private OnSelectSolicitud onSelectSolicitud;

    public void setList(List<clsTasaPreferencial> oList) {
        this.mList = oList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_bandeja_tasacion, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        clsTasaPreferencial refeDTO = mList.get(position);
        holder.bindData( refeDTO, position == mList.size() - 1, onSelectSolicitud );
    }

    @Override
    public int getItemCount() {
        return mList != null ? mList.size() : 0;
    }

    static class ViewHolder extends RecyclerView.ViewHolder{
        TextView txtdni;
        TextView txtnombres;
        LinearLayout llysolicitud;

        public ViewHolder(@NonNull View v) {
            super(v);
            txtdni = v.findViewById(R.id.tvDoc);
            txtnombres = v.findViewById(R.id.tvNombres);
            llysolicitud = v.findViewById(R.id.llysolicitud);
        }
        void bindData(final clsTasaPreferencial dto, boolean isLast, final OnSelectSolicitud onSelectSolicitud ) {
            txtdni.setText( dto.cDni );
            txtnombres.setText( dto.cCliente.toUpperCase() );
            llysolicitud.setOnClickListener(v -> {
                if(onSelectSolicitud != null){
                    onSelectSolicitud.onSelectSolicitud( dto );
                }
            });
        }
    }

    public void setOnSelectSolicitud( OnSelectSolicitud onSelectSolicitud ){
        this.onSelectSolicitud = onSelectSolicitud;
    }

    public interface OnSelectSolicitud {
        void onSelectSolicitud( clsTasaPreferencial oData );
    }



}
