package com.example.nsilva.miapp1.database;

import com.example.nsilva.miapp1.entidad.eVarnegocio;

import java.util.List;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import static androidx.room.OnConflictStrategy.REPLACE;

@Dao
public interface VarNegocioDAO {
    @Insert(onConflict = REPLACE)
    void insert(eVarnegocio Varnegocio);

    @Insert(onConflict = REPLACE)
    void insert(List<eVarnegocio> list);

    @Update
    void update(eVarnegocio Varnegocio);

    @Delete
    void delete(eVarnegocio Varnegocio);

    @Query("select * from tabla_varnegocio where nCodVal=:pnCodVal")
    eVarnegocio getVarnegocio(int pnCodVal);

    @Query("Delete from tabla_varnegocio")
    void TruncateTable();

}
