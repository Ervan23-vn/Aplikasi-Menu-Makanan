package com.example.menumakananapp.ui;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.menumakananapp.R;
import com.example.menumakananapp.adapter.MenuAdapter;
import com.example.menumakananapp.model.MenuMakanan;
import com.example.menumakananapp.repository.MenuRepository;
import com.example.menumakananapp.repository.MenuRepositoryImpl;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    MenuRepository repo;
    RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);

        repo = new MenuRepositoryImpl(this);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        Button btn = findViewById(R.id.btnTambah);
        btn.setOnClickListener(v -> {
            repo.insert(new MenuMakanan("Menu Baru", 10000));
            refresh();
        });

        refresh();
    }

    void refresh() {
        List<MenuMakanan> data = repo.getAll();
        recyclerView.setAdapter(new MenuAdapter(data, new MenuAdapter.Listener() {
            @Override
            public void onClick(MenuMakanan m) {
                editDialog(m);
            }

            @Override
            public void onLongClick(MenuMakanan m) {
                repo.delete(m.getId());
                refresh();
            }
        }));
    }

    void editDialog(MenuMakanan m) {
        View v = getLayoutInflater().inflate(R.layout.dialog_menu, null);
        EditText etNama = v.findViewById(R.id.etNama);
        EditText etHarga = v.findViewById(R.id.etHarga);

        etNama.setText(m.getNama());
        etHarga.setText(String.valueOf(m.getHarga()));

        new AlertDialog.Builder(this)
                .setTitle("Edit Menu")
                .setView(v)
                .setPositiveButton("Update", (d, w) -> {
                    m.setNama(etNama.getText().toString());
                    m.setHarga(Integer.parseInt(etHarga.getText().toString()));
                    repo.update(m);
                    refresh();
                })
                .setNegativeButton("Batal", null)
                .show();
    }
}
