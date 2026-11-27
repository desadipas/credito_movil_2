package com.example.nsilva.miapp1.adaptador;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.entidad.clsSolicitudVacaciones;

import java.util.ArrayList;
import java.util.List;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class clsAdapterConsultaVacaciones extends RecyclerView.Adapter<clsAdapterConsultaVacaciones.ViewHolder> {

    private List<clsSolicitudVacaciones> mList;
    private OnSelectItem onSelectItem;

    public void setList( ArrayList<clsSolicitudVacaciones> mList) {
        this.mList = mList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_consulta_vacaciones, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        clsSolicitudVacaciones refeDTO = mList.get(position);
        holder.bindData( refeDTO, onSelectItem );
    }

    @Override
    public int getItemCount() {
        return mList != null ? mList.size() : 0;
    }

    static class ViewHolder extends RecyclerView.ViewHolder{
        TextView tvUsuario;
        TextView tvNombres,tvFechaInicio,tvDias,tvFechaFin,tvEstado,tvUsuarioAprob;
        LinearLayout llysolicitud;

        public ViewHolder(@NonNull View v) {
            super(v);
            tvUsuario = v.findViewById(R.id.tvUsuario);
            tvNombres = v.findViewById(R.id.tvNombres);
            llysolicitud = v.findViewById(R.id.llysolicitud);
            tvFechaInicio = v.findViewById(R.id.tvFechaInicio);
            tvDias = v.findViewById(R.id.tvDias);
            tvFechaFin = v.findViewById(R.id.tvFechaFin);
            tvEstado = v.findViewById(R.id.tvEstado);
            tvUsuarioAprob = v.findViewById(R.id.tvUsuarioAprob);
        }
        void bindData( final clsSolicitudVacaciones dto, final OnSelectItem onSelectItem){
            tvUsuario.setText( dto.cUser.toUpperCase() );
            tvNombres.setText( dto.cNombres.toUpperCase() );
            tvFechaInicio.setText( dto.dFechaIniVac.toUpperCase() );
            tvDias.setText( String.valueOf( dto.nDiasVaciones));
            tvFechaFin.setText( dto.dFechaFinVac.toUpperCase() );
            tvEstado.setText( dto.cEstado.toUpperCase() );
            tvUsuarioAprob.setText( dto.cUserAprob );
        }
    }

    public interface OnSelectItem{
        void onSelectItem( clsSolicitudVacaciones oData );
    }

    public void setOnSelectItem( OnSelectItem onSelectItem ){
        this.onSelectItem = onSelectItem;
    }
}
