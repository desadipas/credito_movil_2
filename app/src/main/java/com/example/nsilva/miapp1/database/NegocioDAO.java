package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eNegocio;

import java.util.List;

import static androidx.room.OnConflictStrategy.REPLACE;

@Dao
public interface NegocioDAO {

    @Insert(onConflict = REPLACE)
    void insert(eNegocio Negocio);

    @Update
    void update(eNegocio Negocio);

    @Delete
    void delete(eNegocio Negocio);

    @Query("select * from tabla_negocio where cdoc=:psDoc")
    List<eNegocio> ListaNegocio(String psDoc);

    @Query("Delete from tabla_negocio")
    void TruncateTable();

    // Registro en línea (nSolicitud 146) correcto
    @Query("update tabla_negocio set nEnviado=1 where cDoc=:psDoc")
    void MarcarEnviado(String psDoc);


}
