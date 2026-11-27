package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eTarifarioGrupal;

import java.util.List;

@Dao
public interface TarifarioGrupalDAO {

    @Insert
    void insert(eTarifarioGrupal TarifarioGrupal);

    @Update
    void update(eTarifarioGrupal TarifarioGrupal);

    @Delete
    void delete(eTarifarioGrupal TarifarioGrupal);

    @Query("select * from tabla_tarifariogrupal where nCodAge=:pnCodAge and cCodCat=:psCodCat and nPretamoIni<=:pnPretamo and nPrestamoFin>=:pnPretamo")
    List<eTarifarioGrupal> ListaTarifario(int pnCodAge, String psCodCat, Double pnPretamo);

    @Query("Delete from tabla_tarifariogrupal")
    void TruncateTable();


}
