package com.example.menumakananapp.repository;

import com.example.menumakananapp.model.MenuMakanan;
import java.util.List;

public interface MenuRepository {
    void insert(MenuMakanan menu);
    List<MenuMakanan> getAll();
    void update(MenuMakanan menu);
    void delete(int id);
}
