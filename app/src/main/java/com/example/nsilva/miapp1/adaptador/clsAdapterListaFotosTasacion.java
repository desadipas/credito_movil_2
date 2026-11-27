package com.example.nsilva.miapp1.adaptador;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.clsAdapterListaFotos;
import com.example.nsilva.miapp1.entidad.dFotos;

import java.util.ArrayList;
import java.util.List;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class clsAdapterListaFotosTasacion extends RecyclerView.Adapter<clsAdapterListaFotosTasacion.ViewHolder> {

    private ArrayList<dFotos> mList;
    private OnEliminarFoto onEliminarFoto;


    public void setFotoList( ArrayList<dFotos> mList) {
        this.mList = mList;
        notifyDataSetChanged();
    }

    public void setOnEliminarFoto(OnEliminarFoto onEliminarFoto) {
        this.onEliminarFoto = onEliminarFoto;
    }

    public interface OnEliminarFoto {
        void onEliminarFoto(dFotos oRefe);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.lytfotos, parent, false);
        ViewHolder viewHolder = new ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        dFotos refeDTO = mList.get(position);
        holder.bindData(refeDTO, position == mList.size() - 1, onEliminarFoto);
    }

    @Override
    public int getItemCount() {
        return mList != null ? mList.size() : 0;
    }

    static class ViewHolder extends RecyclerView.ViewHolder{
        ImageView imgfoto;
        ImageButton cmddel;
        TextView lbltipofoto;
        public ViewHolder(View v) {
            super(v);
            imgfoto = v.findViewById(R.id.imgfoto);
            cmddel =  v.findViewById(R.id.cmddel);
            lbltipofoto= v.findViewById(R.id.lbltipofoto);
        }

        void bindData(final dFotos refeDTO, boolean isLast, final OnEliminarFoto onEliminarFoto) {
            //vDivider.setVisibility(isLast ? View.GONE : View.VISIBLE);
            imgfoto.setImageBitmap(refeDTO.iFoto);
            lbltipofoto.setText(refeDTO.cTipo);
            cmddel.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (onEliminarFoto != null) {
                        onEliminarFoto.onEliminarFoto(refeDTO);
                    }
                }
            });
        }
    }

}
