package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eTasacion;

import java.util.List;

import static androidx.room.OnConflictStrategy.REPLACE;

@Dao
public interface TasacionDAO {

    @Insert(onConflict = REPLACE)
    void insert(eTasacion Tasacion);

    @Update
    void update(eTasacion Tasacion);

    @Delete
    void delete(eTasacion Tasacion);

    @Query("select * from tabla_tasacion where cdoc=:psDoc")
    List<eTasacion> ListaTasacion(String psDoc);

    @Query("select Max(nID) from tabla_tasacion where cdoc=:psDoc")
    int ListaMaxTasacion(String psDoc);


    @Query("Delete from tabla_tasacion")
    void TruncateTable();

    @Query("Delete from tabla_tasacion where nID=:pnID")
    void EliminaTasacion(long pnID);


}
