package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eArticuloFamilia;

import java.util.List;

@Dao
public interface ArticulofamiliaDAO {

    @Insert
    void insert(eArticuloFamilia ArticuloFamilia);

    @Update
    void update(eArticuloFamilia ArticuloFamilia);

    @Delete
    void delete(eArticuloFamilia ArticuloFamilia);

    @Query("Delete from tabla_articulofamilia")
    void TruncateTable();

    @Query("select * from tabla_articulofamilia Order by cNomFamilia")
    List<eArticuloFamilia> ListaFamilias();


}
