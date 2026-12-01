package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.nsilva.miapp1.entidad.eGrupoComunalSocio;

import java.util.List;

@Dao
public interface GrupoComunalSocioDAO {

    @Insert
    void insertAll(List<eGrupoComunalSocio> socios);

    @Query("select * from tabla_grupocomunalsocio where nIdGrupo = :nIdGrupo order by nOrden")
    List<eGrupoComunalSocio> ListaPorGrupo(int nIdGrupo);

    @Query("Delete from tabla_grupocomunalsocio")
    void TruncateTable();

}
