package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eTarifarioMicroJuniorSemanal;

import java.util.List;

@Dao
public interface TarifarioMicroJuniorSemanalDAO {

    @Insert
    void insert(eTarifarioMicroJuniorSemanal Tarifariomicro);

    @Update
    void update(eTarifarioMicroJuniorSemanal Tarifariomicro);

    @Delete
    void delete(eTarifarioMicroJuniorSemanal Tarifariomicro);

    @Query("select * from tabla_tarifariomicrojuniorsemanal where nCodAge=:pnCodAge and cCodCat=:psCodCat and nPretamoIni<=:pnPretamo and nPrestamoFin>=:pnPretamo")
    List<eTarifarioMicroJuniorSemanal> ListaTarifario(int pnCodAge, String psCodCat, Double pnPretamo);

    @Query("select MIN(nPretamoIni) from tabla_tarifariomicrojuniorsemanal where nCodAge=:pnCodAge and cCodCat=:psCodCat")
    Double ListaTarifarioMontoMin(int pnCodAge, String psCodCat);

    @Query("select MAX(nPrestamoFin) from tabla_tarifariomicrojuniorsemanal where nCodAge=:pnCodAge and cCodCat=:psCodCat")
    Double ListaTarifarioMontoMax(int pnCodAge, String psCodCat);

    @Query("select MIN(nCuotasMin) from tabla_tarifariomicrojuniorsemanal where nCodAge=:pnCodAge and cCodCat=:psCodCat")
    int ListaTarifarioCuotasMin(int pnCodAge, String psCodCat);

    @Query("select MAX(nCuotasMax) from tabla_tarifariomicrojuniorsemanal where nCodAge=:pnCodAge and cCodCat=:psCodCat")
    int ListaTarifarioCuotasMax(int pnCodAge, String psCodCat);

    @Query("Delete from tabla_tarifariomicrojuniorsemanal")
    void TruncateTable();

}
