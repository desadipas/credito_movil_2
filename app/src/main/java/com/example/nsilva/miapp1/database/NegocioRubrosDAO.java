package com.example.nsilva.miapp1.database;

import com.example.nsilva.miapp1.entidad.eNegocioRubros;

import java.util.List;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import static androidx.room.OnConflictStrategy.REPLACE;

@Dao
public interface NegocioRubrosDAO {
    @Insert(onConflict = REPLACE)
    void insert(eNegocioRubros negociosRubros);

    @Update
    void update(eNegocioRubros negociosRubros);

    @Delete
    void delete(eNegocioRubros negociosRubros);

    @Query("select * from tabla_negociorubro where cDoc=:psDoc")
    List<eNegocioRubros> ListaNegocioRubro(String psDoc);

    @Query("select * from tabla_negociorubro where nCodEval=:pnCodEval")
    List<eNegocioRubros> ListaNegocioRubroEval(int pnCodEval);

    @Query("Delete from tabla_negociorubro")
    void TruncateTable();

    @Query("Delete from tabla_negociorubro where cDoc=:psDoc")
    void EliminaNegocioRubro(String psDoc);
}
