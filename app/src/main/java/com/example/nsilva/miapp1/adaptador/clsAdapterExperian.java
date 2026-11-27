package com.example.nsilva.miapp1.adaptador;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.clsCatalogocodigos;
import com.example.nsilva.miapp1.clsScore;

import java.util.ArrayList;
import java.util.List;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class clsAdapterExperian extends RecyclerView.Adapter<clsAdapterExperian.ViewHolder> {

    private List<clsCatalogocodigos> mList;

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_comportamiento_pago, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        clsCatalogocodigos refeDTO = mList.get(position);
        holder.bindData( refeDTO);
    }

    @Override
    public int getItemCount() {
        return mList != null ? mList.size() : 0;
    }

    static class ViewHolder extends RecyclerView.ViewHolder{
        TextView tvDescripcion;
        TextView tvDato;

        public ViewHolder(@NonNull View v) {
            super(v);
            tvDescripcion = v.findViewById(R.id.tvDescripcion);
            tvDato = v.findViewById(R.id.tvDato);
        }
        void bindData( final clsCatalogocodigos dto){
            tvDescripcion.setText( dto.cDescripcion.toUpperCase() );
            tvDato.setText( dto.cValor.toUpperCase() );
        }

    }

    public void setList( ArrayList<clsCatalogocodigos> mList) {
        this.mList = mList;
        notifyDataSetChanged();
    }

}
