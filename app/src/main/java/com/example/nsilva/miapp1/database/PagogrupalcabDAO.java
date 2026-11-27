package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.ePagogrupalcabecera;

import java.util.List;

import static androidx.room.OnConflictStrategy.REPLACE;

@Dao
public interface PagogrupalcabDAO {

    @Insert(onConflict = REPLACE)
    void insert(ePagogrupalcabecera Pagogrupalcabecera);

    @Update
    void update(ePagogrupalcabecera Pagogrupalcabecera);

    @Delete
    void delete(ePagogrupalcabecera Pagogrupalcabecera);

    @Query("select * from tabla_pagogrupalcabecera order by cNombre")
    List<ePagogrupalcabecera> ListaGrupos();

    @Query("Delete from tabla_pagogrupalcabecera")
    void TruncateTable();

}
