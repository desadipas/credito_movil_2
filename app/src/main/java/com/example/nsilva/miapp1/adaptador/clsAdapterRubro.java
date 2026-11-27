package com.example.nsilva.miapp1.adaptador;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.nsilva.miapp1.R;
import com.example.nsilva.miapp1.entidad.Rubro;

import java.util.ArrayList;
import java.util.List;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class clsAdapterRubro extends RecyclerView.Adapter<clsAdapterRubro.ViewHolder> {

    private List<Rubro> lista;
    private boolean showActions;


    public clsAdapterRubro(List<Rubro> lista, OnRubroAction listener, OnDataChanged dataListener, boolean showActions ) {
        this.lista = lista;
        this.listener = listener;
        this.dataListener = dataListener;
        this.showActions = showActions;
    }

    public clsAdapterRubro(List<Rubro> lista, OnRubroAction listener, OnDataChanged dataListener ) {
        this.lista = lista;
        this.listener = listener;
        this.dataListener = dataListener;
        this.showActions = true;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_rubro, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int pos) {
        Rubro r = lista.get(pos);
        h.tvRubro.setText(r.nombre);
        h.tvVentas.setText( "Venta Mensual: S/ " +  (r.ventaMensualDN + r.ventaMensualDB ) );
        h.tvUtilidad.setText( "Utilidad Mensual: S/ " + ( r.UtilidadDN + r.UtilidadDB ) );

        h.ibEdit.setOnClickListener(v -> listener.onEdit(r, pos));
        h.ibDelete.setOnClickListener(v -> listener.onDelete(pos));

        h.tvUtilidadPorcDN.setText( "Utilidad DN: " + r.UtilidadPorcDN + " %" );
        h.tvUtilidadPorcDB.setText( "Utilidad DB: " + r.UtilidadPorcDB + " %" );

        h.ibEdit.setVisibility(showActions ? View.VISIBLE : View.GONE);
        h.ibDelete.setVisibility(showActions ? View.VISIBLE : View.GONE);
        h.ibShow.setVisibility(!showActions ? View.VISIBLE : View.GONE);
        h.ibShow.setOnClickListener(v -> listener.onEdit(r, pos));
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvRubro;
        TextView tvVentas;
        TextView tvUtilidad;
        LinearLayout llyRubro;
        ImageButton ibEdit;
        ImageButton ibDelete;
        TextView tvUtilidadPorcDN;
        TextView tvUtilidadPorcDB;
        ImageButton ibShow;

        public ViewHolder(@NonNull View v) {
            super(v);
            llyRubro = v.findViewById(R.id.llyRubro);
            tvRubro = v.findViewById(R.id.tvRubro);
            tvVentas = v.findViewById(R.id.tvVentas);
            tvUtilidad = v.findViewById(R.id.tvUtilidad);
            ibEdit = v.findViewById(R.id.ibEdit);
            ibDelete = v.findViewById(R.id.ibDelete);
            tvUtilidadPorcDN = v.findViewById(R.id.tvUtilidadPorcDN);
            tvUtilidadPorcDB = v.findViewById(R.id.tvUtilidadPorcDB);
            ibShow = v.findViewById(R.id.ibShow);
        }

    }

    public void agregarRubro(Rubro rubro) {
        lista.add(rubro);
        notifyItemInserted(lista.size() - 1);
        notifyDataChangedToHost();
    }

    public void update(int pos, Rubro rubro) {
        lista.set(pos, rubro);
        notifyItemChanged(pos);
        notifyDataChangedToHost();

    }

    public void remove(int pos) {
        lista.remove(pos);
        notifyItemRemoved(pos);
        notifyDataChangedToHost();
    }

    public interface OnRubroAction {
        void onEdit(Rubro rubro, int position);
        void onDelete(int position);
    }

    public interface OnDataChanged {
        void onChanged(List<Rubro> data);
    }

    public List<Rubro> getData() {
        return new ArrayList<>(lista); // copia segura
    }

    private void notifyDataChangedToHost() {
        if (dataListener != null) {
            dataListener.onChanged(new ArrayList<>(lista)); // copia segura
        }
    }

    public void addAll(List<Rubro> nuevos) {
        if (nuevos == null || nuevos.isEmpty()) return;
        int start = lista.size();
        lista.addAll(nuevos);
        notifyItemRangeInserted(start, nuevos.size());
        notifyDataChangedToHost();
    }

    private OnRubroAction listener;
    private OnDataChanged dataListener;

}
