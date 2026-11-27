package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eAprobacionimagenes;

import java.util.List;

@Dao
public interface AprobacionimagenesDAO {

    @Insert
    void insert(eAprobacionimagenes Aprobacionimagenes);

    @Update
    void update(eAprobacionimagenes Aprobacionimagenes);

    @Delete
    void delete(eAprobacionimagenes Aprobacionimagenes);

    @Query("Delete from tabla_aprobacionimagenes")
    void TruncateTable();

    @Query("select * from tabla_aprobacionimagenes where cDoc=:psDoc ")
    List<eAprobacionimagenes> ListaAprobacionimagenes(String psDoc);

    @Query("delete from tabla_aprobacionimagenes where cDoc=:psDoc ")
    void DeleteAprobacionimagenesDoc(String psDoc);

}
