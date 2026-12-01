package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.nsilva.miapp1.entidad.eGrupoComunalCargo;

import java.util.List;

@Dao
public interface GrupoComunalCargoDAO {

    @Insert
    void insertAll(List<eGrupoComunalCargo> cargos);

    @Query("select * from tabla_grupocomunalcargo where nIdGrupo = :nIdGrupo order by nOrden")
    List<eGrupoComunalCargo> ListaPorGrupo(int nIdGrupo);

    @Query("Delete from tabla_grupocomunalcargo")
    void TruncateTable();

}
