package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eAmpliaciones;

import java.util.List;

@Dao
public interface AmpliacionesDAO {

    @Insert
    void insert(eAmpliaciones Ampliaciones);

    @Update
    void update(eAmpliaciones Ampliaciones);

    @Delete
    void delete(eAmpliaciones Ampliaciones);

    @Query("Delete from tabla_ampliaciones")
    void TruncateTable();

    @Query("select * from tabla_ampliaciones")
    List<eAmpliaciones> ListaAmpliaciones();
}
