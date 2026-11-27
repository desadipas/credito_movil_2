package com.example.nsilva.miapp1.adaptador;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.entidad.clsAsigAbonAsesorGrupal;

import java.util.ArrayList;
import java.util.List;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class clsAdapterAsigAsesor extends RecyclerView.Adapter<clsAdapterAsigAsesor.ViewHolder>{

    private List<clsAsigAbonAsesorGrupal> mList;
    private OnSelectItem onSelectItem;

    public void setList( ArrayList<clsAsigAbonAsesorGrupal> mList) {
        this.mList = mList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_asignarasesorgrupo, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        clsAsigAbonAsesorGrupal refeDTO = mList.get(position);
        holder.bindData( refeDTO, onSelectItem );
    }

    @Override
    public int getItemCount() {
        return mList != null ? mList.size() : 0;
    }

    static class ViewHolder extends RecyclerView.ViewHolder{
        TextView tvDni;
        TextView tvNombre;
        TextView tvCredito;
        TextView tvPrestamo;
        TextView tvDeuda;
        TextView tvDistritoNeg;
        TextView tvZonaNeg;
        TextView tvDistritoDom;
        TextView tvZonaDom;
        LinearLayout llysolicitud;

        public ViewHolder(@NonNull View v) {
            super(v);
            tvDni = v.findViewById(R.id.tvDni);
            tvNombre = v.findViewById(R.id.tvNombre);
            tvCredito = v.findViewById(R.id.tvCredito);
            tvPrestamo = v.findViewById(R.id.tvPrestamo);
            tvDeuda = v.findViewById(R.id.tvDeuda);
            tvDistritoNeg = v.findViewById(R.id.tvDistritoNeg);
            tvZonaNeg = v.findViewById(R.id.tvZonaNeg);
            tvDistritoDom = v.findViewById(R.id.tvDistritoDom);
            tvZonaDom = v.findViewById(R.id.tvZonaDom);
            llysolicitud = v.findViewById(R.id.llysolicitud);
        }
        void bindData( final clsAsigAbonAsesorGrupal dto, final OnSelectItem onSelectItem){
            tvDni.setText( dto.cDoc.toUpperCase() );
            tvNombre.setText( dto.cCliente.toUpperCase() );
            tvCredito.setText( String.valueOf( dto.nCodCred ) );
            tvPrestamo.setText( String.valueOf( dto.nPrestamo ) );
            tvDeuda.setText( String.valueOf( dto.nDeudaVigente ) );
            tvDistritoNeg.setText( dto.cDistritoNeg.toUpperCase() );
            tvZonaNeg.setText( dto.cZonaNeg.toUpperCase() );
            tvDistritoDom.setText( dto.cDistritoDom.toUpperCase() );
            tvZonaDom.setText( dto.cZonaDom.toUpperCase() );

            llysolicitud.setOnClickListener(v -> {
                if(onSelectItem != null){
                    onSelectItem.onSelectItem( dto );
                }
            });
        }
    }

    public interface OnSelectItem{
        void onSelectItem( clsAsigAbonAsesorGrupal oData );
    }

    public void setOnSelectItem( OnSelectItem onSelectItem ){
        this.onSelectItem = onSelectItem;
    }

}
