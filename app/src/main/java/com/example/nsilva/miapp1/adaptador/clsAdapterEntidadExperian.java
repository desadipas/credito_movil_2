package com.example.nsilva.miapp1.adaptador;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.clsCreditosAAprobar;

import java.util.ArrayList;
import java.util.List;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class clsAdapterEntidadExperian extends RecyclerView.Adapter<clsAdapterEntidadExperian.ViewHolder> {

    private List<clsCreditosAAprobar> mList;

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_entidad, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        clsCreditosAAprobar refeDTO = mList.get(position);
        holder.bindData( refeDTO);
    }

    @Override
    public int getItemCount() {
        return mList != null ? mList.size() : 0;
    }

    static class ViewHolder extends RecyclerView.ViewHolder{
        TextView tvEntidad;
        TextView tvSaldoDeuda;
        TextView tvCal;
        TextView tvDiaVen;

        public ViewHolder(@NonNull View v) {
            super(v);
            tvEntidad = v.findViewById(R.id.tvEntidad);
            tvSaldoDeuda = v.findViewById(R.id.tvSaldoDeuda);
            tvCal = v.findViewById(R.id.tvCal);
            tvDiaVen = v.findViewById(R.id.tvDiaVen);
        }
        void bindData( final clsCreditosAAprobar dto){
            tvEntidad.setText( dto.cDoc.toUpperCase() );
            tvCal.setText( dto.ESTADO.toUpperCase() );
            tvSaldoDeuda.setText( dto.credito);
            tvDiaVen.setText( dto.Cliente );
        }
    }

    public void setList( ArrayList<clsCreditosAAprobar> mList) {
        this.mList = mList;
        notifyDataSetChanged();
    }

}
