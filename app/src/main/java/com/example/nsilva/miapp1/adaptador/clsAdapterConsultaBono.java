package com.example.nsilva.miapp1.adaptador;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.entidad.clsBono;

import java.util.List;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class clsAdapterConsultaBono extends RecyclerView.Adapter<clsAdapterConsultaBono.ViewHolder> {

    private List<clsBono> mList;

    public void setList(List<clsBono> oList) {
        this.mList = oList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_bono, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        clsBono refeDTO = mList.get(position);
        holder.bindData( refeDTO, position == mList.size() - 1 );
    }

    @Override
    public int getItemCount() {
        return mList != null ? mList.size() : 0;
    }

    static class ViewHolder extends RecyclerView.ViewHolder{

        TextView tvConcepto;
        TextView tvMontoBono;
        TextView tvMeta;
        TextView tvComision;
        TextView tvMetaReal;
        View vDivider;

        public ViewHolder(@NonNull View v) {
            super(v);
            tvConcepto = v.findViewById(R.id.tvConcepto);
            tvMontoBono = v.findViewById(R.id.tvMontoBono);
            tvMeta = v.findViewById(R.id.tvMeta);
            tvComision = v.findViewById(R.id.tvComision);
            tvMetaReal = v.findViewById(R.id.tvMetaReal);
            vDivider = v.findViewById(R.id.v_divider);
        }
        void bindData(final clsBono dto, boolean isLast ) {
            vDivider.setVisibility(isLast ? View.GONE : View.VISIBLE);
            tvConcepto.setText( dto.cConcepto.toUpperCase() );
            tvMontoBono.setText( String.valueOf( dto.nMontoBono ) );
            tvMeta.setText( String.valueOf( dto.nMeta ) );
            tvComision.setText( String.valueOf( dto.nComision ) );
            tvMetaReal.setText( String.valueOf( dto.nMetaReal ) );

        }
    }
}
