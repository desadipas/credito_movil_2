package com.example.nsilva.miapp1.adaptador;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.entidad.dEntidad;
import java.util.ArrayList;
import java.util.List;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class clsAdapterEntidad extends RecyclerView.Adapter<clsAdapterEntidad.ViewHolder> {

    private List<dEntidad> lista;

    public clsAdapterEntidad(List<dEntidad> lista, OnEntidadAction listener, OnDataChanged dataListener ) {
        this.lista = lista;
        this.listener = listener;
        this.dataListener = dataListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_entidad_deuda, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int pos) {
        dEntidad r = lista.get(pos);
        h.tvEntidad.setText(r.nombre);
        h.tvDeuda.setText( "S/ " +  (r.deuda ) );
        h.ibEdit.setOnClickListener(v -> listener.onEdit(r, pos));
        h.ibDelete.setOnClickListener(v -> listener.onDelete(pos));
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvEntidad;
        TextView tvDeuda;
        ImageButton ibEdit;
        ImageButton ibDelete;

        public ViewHolder(@NonNull View v) {
            super(v);
            tvEntidad = v.findViewById(R.id.tvEntidad);
            tvDeuda = v.findViewById(R.id.tvDeuda);

            ibEdit = v.findViewById(R.id.ibEdit);
            ibDelete = v.findViewById(R.id.ibDelete);
        }

    }

    public void agregarEntidad(dEntidad entidad) {
        lista.add(entidad);
        notifyItemInserted(lista.size() - 1);
        notifyDataChangedToHost();
    }

    public void update(int pos, dEntidad entidad) {
        lista.set(pos, entidad);
        notifyItemChanged(pos);
        notifyDataChangedToHost();

    }

    public void remove(int pos) {
        lista.remove(pos);
        notifyItemRemoved(pos);
        notifyDataChangedToHost();
    }

    public interface OnEntidadAction {
        void onEdit(dEntidad rubro, int position);
        void onDelete(int position);
    }

    public interface OnDataChanged {
        void onChanged(List<dEntidad> data);
    }

    public List<dEntidad> getData() {
        return new ArrayList<>(lista); // copia segura
    }

    private void notifyDataChangedToHost() {
        if (dataListener != null) {
            dataListener.onChanged(new ArrayList<>(lista)); // copia segura
        }
    }

    public void addAll(List<dEntidad> nuevos) {
        if (nuevos == null || nuevos.isEmpty()) return;
        int start = lista.size();
        lista.addAll(nuevos);
        notifyItemRangeInserted(start, nuevos.size());
        notifyDataChangedToHost();
    }

    private OnEntidadAction listener;
    private OnDataChanged dataListener;
}
