package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eNegocioConsumo;

import java.util.List;

import static androidx.room.OnConflictStrategy.REPLACE;

@Dao
public interface NegocioconsumoDAO {

    @Insert(onConflict = REPLACE)
    void insert(eNegocioConsumo Evaluacion);

    @Update
    void update(eNegocioConsumo Evaluacion);

    @Delete
    void delete(eNegocioConsumo Evaluacion);

    @Query("select * from tabla_negocioconsumo where cdoc=:psDoc")
    List<eNegocioConsumo> ListaEvaluacion(String psDoc);

    @Query("Delete from tabla_negocioconsumo")
    void TruncateTable();

}
