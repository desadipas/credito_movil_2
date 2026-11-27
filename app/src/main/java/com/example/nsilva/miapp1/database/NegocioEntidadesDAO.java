package com.example.nsilva.miapp1.database;

import com.example.nsilva.miapp1.entidad.eNegocioEntidades;

import java.util.List;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import static androidx.room.OnConflictStrategy.REPLACE;

@Dao
public interface NegocioEntidadesDAO {
    @Insert(onConflict = REPLACE)
    void insert(eNegocioEntidades negocioEntidades);

    @Update
    void update(eNegocioEntidades negocioEntidades);

    @Delete
    void delete(eNegocioEntidades negocioEntidades);

    @Query("select * from tabla_negocioentidad where cDoc=:psDoc")
    List<eNegocioEntidades> ListaNegocioEntidad(String psDoc);

    @Query("select * from tabla_negocioentidad where nCodEval=:pnCodEval")
    List<eNegocioEntidades> ListaNegocioEntidadEval( int pnCodEval);

    @Query("Delete from tabla_negocioentidad")
    void TruncateTable();

    @Query("Delete from tabla_negocioentidad where cDoc=:psDoc")
    void EliminaNegocioEntidad(String psDoc);
}
