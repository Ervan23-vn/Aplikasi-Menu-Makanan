package com.example.menumakananapp.repository;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.menumakananapp.database.DatabaseHelper;
import com.example.menumakananapp.model.MenuMakanan;

import java.util.ArrayList;
import java.util.List;

public class MenuRepositoryImpl implements MenuRepository {

    private DatabaseHelper dbHelper;

    public MenuRepositoryImpl(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    @Override
    public void insert(MenuMakanan menu) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("nama", menu.getNama());
        cv.put("harga", menu.getHarga());
        db.insert("menu", null, cv);
    }

    @Override
    public List<MenuMakanan> getAll() {
        List<MenuMakanan> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM menu", null);

        while (c.moveToNext()) {
            list.add(new MenuMakanan(
                    c.getInt(0),
                    c.getString(1),
                    c.getInt(2)
            ));
        }
        c.close();
        return list;
    }

    @Override
    public void update(MenuMakanan menu) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("nama", menu.getNama());
        cv.put("harga", menu.getHarga());
        db.update("menu", cv, "id=?", new String[]{String.valueOf(menu.getId())});
    }

    @Override
    public void delete(int id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.delete("menu", "id=?", new String[]{String.valueOf(id)});
    }
}
