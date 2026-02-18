package com.example.listaelementos;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ElementoAdapter extends RecyclerView.Adapter<ElementoAdapter.ViewHolder> {

    private List<Elemento> listaElementos;

    public ElementoAdapter(List<Elemento> listaElementos) {
        this.listaElementos = listaElementos;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_elemento, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Elemento elemento = listaElementos.get(position);

        holder.imgElemento.setImageResource(elemento.getImagen());
        holder.txtTitulo.setText(elemento.getTitulo());
        holder.txtDescripcion.setText(elemento.getDescripcion());
    }

    @Override
    public int getItemCount() {
        return listaElementos.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView imgElemento;
        TextView txtTitulo, txtDescripcion;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            imgElemento = itemView.findViewById(R.id.imgElemento);
            txtTitulo = itemView.findViewById(R.id.txtTitulo);
            txtDescripcion = itemView.findViewById(R.id.txtDescripcion);
        }
    }
}
