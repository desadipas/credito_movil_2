package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eGestoresCobranza;

import java.util.List;
@Dao
public interface GestoresCobranzaDAO {


    @Insert
    void insert(eGestoresCobranza GestoresCobranza);

    @Update
    void update(eGestoresCobranza GestoresCobranza);

    @Delete
    void delete(eGestoresCobranza GestoresCobranza);

    @Query("Delete from tabla_gestorescobranza")
    void TruncateTable();

    @Query("select * from tabla_gestorescobranza")
    List<eGestoresCobranza> ListaGestoresCobranza();

}
