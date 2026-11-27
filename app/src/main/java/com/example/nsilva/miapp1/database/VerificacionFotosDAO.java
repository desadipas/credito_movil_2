package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eVerificacionFotos;

import java.util.List;

import static androidx.room.OnConflictStrategy.REPLACE;

@Dao
public interface VerificacionFotosDAO {

    @Insert(onConflict = REPLACE)
    void insert(eVerificacionFotos VerificacionFotos);

    @Update
    void update(eVerificacionFotos VerificacionFotos);

    @Delete
    void delete(eVerificacionFotos VerificacionFotos);

    @Query("select * from tabla_verificacionfotos where cdoc=:psDoc")
    List<eVerificacionFotos> Listaverificacionfotos(String psDoc);

    @Query("Delete from tabla_verificacionfotos")
    void TruncateTable();

    @Query("delete from tabla_verificacionfotos where cdoc=:psDoc")
    void EliminaFotosVerif(String psDoc);



}
