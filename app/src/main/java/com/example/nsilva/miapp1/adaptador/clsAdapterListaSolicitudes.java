package com.example.nsilva.miapp1.adaptador;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.model.response.clsConsultaSolicitudes;

import java.util.List;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class clsAdapterListaSolicitudes extends RecyclerView.Adapter<clsAdapterListaSolicitudes.ViewHolder>{
    private List<clsConsultaSolicitudes> mList;
    private OnSelectSolicitud onSelectSolicitud;

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_solicitudes, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        clsConsultaSolicitudes refeDTO = mList.get(position);
        holder.bindData( refeDTO, position == mList.size() - 1, onSelectSolicitud );
    }

    @Override
    public int getItemCount() {
        return mList != null ? mList.size() : 0;
    }

    static class ViewHolder extends RecyclerView.ViewHolder{
        TextView txtdni;
        TextView txtnombres;
        TextView txtproductosol;
        TextView txtmontoaprobado;
        TextView txtcuotaaprobada;
        TextView txtestadosol;
        TextView txtusuario;
        View vDivider;
        LinearLayout llysolicitud;

        public ViewHolder(@NonNull View v) {
            super(v);
            txtdni = v.findViewById(R.id.txtdni);
            txtnombres = v.findViewById(R.id.txtnombres);
            txtproductosol= v.findViewById(R.id.txtproductosol);
            txtmontoaprobado = v.findViewById(R.id.txtmontoaprobado);
            txtcuotaaprobada = v.findViewById(R.id.txtcuotaaprobada);
            txtestadosol = v.findViewById(R.id.txtestadosol);
            txtusuario = v.findViewById(R.id.txtusuario);
            llysolicitud = v.findViewById(R.id.llysolicitud);
        }

        void bindData(final clsConsultaSolicitudes dto, boolean isLast, final OnSelectSolicitud onSelectSolicitud ) {
            //vDivider.setVisibility(isLast ? View.GONE : View.VISIBLE);
            txtdni.setText( dto.cDoc );
            txtnombres.setText( dto.cCliente.toUpperCase() );
            txtproductosol.setText( dto.cProd.toUpperCase() );
            txtmontoaprobado.setText( String.valueOf(dto.nPrestamo ) );
            txtcuotaaprobada.setText( String.valueOf(dto.nCuotas ) );
            txtestadosol.setText( dto.cEstado.toUpperCase() );
            txtusuario.setText( dto.cUsuOrig.toUpperCase() );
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

    public interface OnSelectSolicitud {
        void onSelectSolicitud( clsConsultaSolicitudes oData );
    }

    public void setOnSelectSolicitud( OnSelectSolicitud onSelectSolicitud ){
        this.onSelectSolicitud = onSelectSolicitud;
    }
    public void setList(List<clsConsultaSolicitudes> oList) {
        this.mList = oList;
        notifyDataSetChanged();
    }


}
