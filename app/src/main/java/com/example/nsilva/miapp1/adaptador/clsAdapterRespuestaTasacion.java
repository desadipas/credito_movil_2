package com.example.nsilva.miapp1.adaptador;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.entidad.clsTasacionCliente;

import java.util.List;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class clsAdapterRespuestaTasacion extends RecyclerView.Adapter<clsAdapterRespuestaTasacion.ViewHolder>{

    private List<clsTasacionCliente> mList;
    private OnSelectSolicitud onSelectSolicitud;

    public void setList(List<clsTasacionCliente> oList) {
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
        clsTasacionCliente refeDTO = mList.get(position);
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
        void bindData(final clsTasacionCliente dto, boolean isLast, final OnSelectSolicitud onSelectSolicitud ) {
            //vDivider.setVisibility(isLast ? View.GONE : View.VISIBLE);
            txtdni.setText( dto.cDoc );
            txtnombres.setText( dto.cNombresApellidos.toUpperCase() );
            llysolicitud.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if(onSelectSolicitud != null){
                        onSelectSolicitud.onSelectSolicitud( dto );
                    }
                }
            });
        }
    }

    public void setOnSelectSolicitud( OnSelectSolicitud onSelectSolicitud ){
        this.onSelectSolicitud = onSelectSolicitud;
    }

    public interface OnSelectSolicitud {
        void onSelectSolicitud( clsTasacionCliente oData );
    }
}
