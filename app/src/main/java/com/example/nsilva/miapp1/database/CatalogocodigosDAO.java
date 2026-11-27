package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eCatalogocodigos;

import java.util.List;

@Dao
public interface CatalogocodigosDAO {

    @Insert
    void insert(eCatalogocodigos Catalogocodigos);

    @Update
    void update(eCatalogocodigos Catalogocodigos);

    @Delete
    void delete(eCatalogocodigos Catalogocodigos);

    @Query("select * from tabla_catalogocodigos")
    List<eCatalogocodigos> ListaCatalogocodigos();

    @Query("Delete from tabla_catalogocodigos")
    void TruncateTable();

    @Query("select count(*) from tabla_catalogocodigos")
    int NumeroRegistros();

    @Query("select * from tabla_catalogocodigos where nCodigo=:pnCodigo and cValor=:psValorCod")
    List<eCatalogocodigos> ListaValorCodigo(int pnCodigo, String psValorCod);

    @Query("select * from tabla_catalogocodigos where nCodigo=:pnCodigo and cValor<>:psValorCod")
    List<eCatalogocodigos> ListaValoresCodigo(int pnCodigo, String psValorCod);


    @Query("select * from tabla_catalogocodigos where nCodigo=:pnCodigo")
    List<eCatalogocodigos> ListaValoresTotalCodigo(int pnCodigo);

}
