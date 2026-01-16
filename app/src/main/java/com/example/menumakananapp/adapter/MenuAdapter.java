package com.example.menumakananapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.menumakananapp.R;
import com.example.menumakananapp.model.MenuMakanan;

import java.util.List;

public class MenuAdapter extends RecyclerView.Adapter<MenuAdapter.ViewHolder> {

    public interface Listener {
        void onClick(MenuMakanan menu);
        void onLongClick(MenuMakanan menu);
    }

    private List<MenuMakanan> list;
    private Listener listener;

    public MenuAdapter(List<MenuMakanan> list, Listener listener) {
        this.list = list;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_menu, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int i) {
        MenuMakanan m = list.get(i);
        h.tvNama.setText(m.getNama());
        h.tvHarga.setText("Rp " + m.getHarga());

        h.itemView.setOnClickListener(v -> listener.onClick(m));
        h.itemView.setOnLongClickListener(v -> {
            listener.onLongClick(m);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNama, tvHarga;
        ViewHolder(View v) {
            super(v);
            tvNama = v.findViewById(R.id.tvNama);
            tvHarga = v.findViewById(R.id.tvHarga);
        }
    }
}
