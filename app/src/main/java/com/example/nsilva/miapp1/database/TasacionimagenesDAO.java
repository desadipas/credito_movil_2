package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eTasacionimagenes;

import java.util.List;

import static androidx.room.OnConflictStrategy.REPLACE;

@Dao
public interface TasacionimagenesDAO {

    @Insert(onConflict = REPLACE)
    void insert(eTasacionimagenes Tasacionimagenes);

    @Update
    void update(eTasacionimagenes Tasacionimagenes);

    @Delete
    void delete(eTasacionimagenes Tasacionimagenes);

    @Query("select * from tabla_tasacionimagenes where cdoc=:psDoc and nIDtasacion=:pnIdTasacion")
    List<eTasacionimagenes> ListaTasacionImagenes(String psDoc, long pnIdTasacion);

    @Query("Delete from tabla_tasacionimagenes")
    void TruncateTable();

    @Query("Delete from tabla_tasacionimagenes where nIDtasacion=:pnIDtasacion")
    void EliminaImagenes(long pnIDtasacion);

}
