package com.example.nsilva.miapp1.adaptador;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.database.AppDatabas;
import com.example.nsilva.miapp1.entidad.eVerificacionReferencia;

import java.util.List;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class clsAdapterListaReferencia extends RecyclerView.Adapter<clsAdapterListaReferencia.ViewHolder>{
    AppDatabas appDatabase;
    private List<eVerificacionReferencia> refeList;
    private OnEliminarReferencia onEliminarReferencia;

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_referencia, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, final int position) {
        eVerificacionReferencia refeDTO = refeList.get(position);
        holder.bindData(refeDTO, position == refeList.size() - 1, onEliminarReferencia);
    }

    @Override
    public int getItemCount() {
        return refeList != null ? refeList.size() : 0;
    }

    static class ViewHolder extends RecyclerView.ViewHolder{
        TextView lblRecomendacion;
        ImageButton cmddel;
        TextView lblNombres;
        TextView lblTelfono;
        View vDivider;

        public ViewHolder(@NonNull View v) {
            super(v);
            lblNombres = v.findViewById(R.id.lblNombres);
            cmddel = v.findViewById(R.id.cmddel);
            lblRecomendacion= v.findViewById(R.id.lblRecomienda);
            vDivider = v.findViewById(R.id.v_divider);
            lblTelfono = v.findViewById(R.id.lblTelefono);
        }

        void bindData(final eVerificacionReferencia refeDTO, boolean isLast, final OnEliminarReferencia onEliminarRefe) {
            vDivider.setVisibility(isLast ? View.GONE : View.VISIBLE);
            lblNombres.setText( refeDTO.cNombres.toUpperCase() );
            lblRecomendacion.setText( refeDTO.cRecomienda.toUpperCase() );
            lblTelfono.setText( refeDTO.cTelefono );
            cmddel.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (onEliminarRefe != null) {
                        onEliminarRefe.onEliminarReferencia(refeDTO);
                    }
                }
            });
        }


    }

    public void setReferenciaList(List<eVerificacionReferencia> refeList) {
        this.refeList = refeList;
        notifyDataSetChanged();
    }

    public void setOnEliminarJoya(OnEliminarReferencia onEliminarRefe) {
        this.onEliminarReferencia = onEliminarRefe;
    }

    public interface OnEliminarReferencia {
        void onEliminarReferencia(eVerificacionReferencia oRefe);
    }
}
