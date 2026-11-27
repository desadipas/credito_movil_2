package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eTarifarioMicro;

import java.util.List;

@Dao
public interface TarifariomicroDAO {

    @Insert
    void insert(eTarifarioMicro Tarifariomicro);

    @Update
    void update(eTarifarioMicro Tarifariomicro);

    @Delete
    void delete(eTarifarioMicro Tarifariomicro);

    @Query("select * from tabla_tarifariomicro where nCodAge=:pnCodAge and cCodCat=:psCodCat and nPretamoIni<=:pnPretamo and nPrestamoFin>=:pnPretamo")
    List<eTarifarioMicro> ListaTarifario(int pnCodAge, String psCodCat, Double pnPretamo);

    @Query("select * from tabla_tarifariomicro where nCodAge=:pnCodAge and nPretamoIni<=:pnPretamo and nPrestamoFin>=:pnPretamo and nProd=:pnProd")
    List<eTarifarioMicro> ListaTarifarioCrediPlus(int pnCodAge,  Double pnPretamo, int pnProd);

    @Query("select * from tabla_tarifariomicro where nCodAge=:pnCodAge  and nPretamoIni<=:pnPretamo and nPrestamoFin>=:pnPretamo and nProd=10")
    List<eTarifarioMicro> ListaTarifarioCrediPlus(int pnCodAge,  Double pnPretamo);

    @Query("select * from tabla_tarifariomicro where nCodAge=:pnCodAge  and nPretamoIni<=:pnPretamo and nPrestamoFin>=:pnPretamo and nProd=9")
    List<eTarifarioMicro> ListaTarifarioGrupal(int pnCodAge,  Double pnPretamo);

    @Query("select * from tabla_tarifariomicro where nCodAge=:pnCodAge  and nPretamoIni<=:pnPretamo and nPrestamoFin>=:pnPretamo and nProd=11")
    List<eTarifarioMicro> ListaTarifarioPyme14(int pnCodAge,  Double pnPretamo);

    @Query("select * from tabla_tarifariomicro where nCodAge=:pnCodAge  and nPretamoIni<=:pnPretamo and nPrestamoFin>=:pnPretamo and nProd=12")
    List<eTarifarioMicro> ListaTarifarioQuincenal(int pnCodAge,  Double pnPretamo);

    @Query("select * from tabla_tarifariomicro where nCodAge=1 ")
    List<eTarifarioMicro> ListaTarifarioCategorias();

    @Query("select MIN(nPretamoIni) from tabla_tarifariomicro where nCodAge=:pnCodAge and cCodCat=:psCodCat")
    Double ListaTarifarioMontoMin(int pnCodAge, String psCodCat);

    @Query("select MIN(nPretamoIni) from tabla_tarifariomicro where nCodAge=:pnCodAge and nProd=:pnProd")
    Double ListaTarifarioMontoMinCrediPlus(int pnCodAge,  int pnProd);

    @Query("select MAX(nPrestamoFin) from tabla_tarifariomicro where nCodAge=:pnCodAge and cCodCat=:psCodCat")
    Double ListaTarifarioMontoMax(int pnCodAge, String psCodCat);

    @Query("select MAX(nPrestamoFin) from tabla_tarifariomicro where nCodAge=:pnCodAge  and nProd=:pnProd")
    Double ListaTarifarioMontoMaxCrediPlus(int pnCodAge, int pnProd);

    @Query("select MIN(nCuotasMin) from tabla_tarifariomicro where nCodAge=:pnCodAge and cCodCat=:psCodCat")
    int ListaTarifarioCuotasMin(int pnCodAge, String psCodCat);

    @Query("select MIN(nCuotasMin) from tabla_tarifariomicro where nCodAge=:pnCodAge  and nProd=:pnProd")
    int ListaTarifarioCuotasMinCrediPlus(int pnCodAge,  int pnProd);

    @Query("select MAX(nCuotasMax) from tabla_tarifariomicro where nCodAge=:pnCodAge and cCodCat=:psCodCat")
    int ListaTarifarioCuotasMax(int pnCodAge, String psCodCat);

    @Query("select MAX(nCuotasMax) from tabla_tarifariomicro where nCodAge=:pnCodAge  and nProd=:pnProd")
    int ListaTarifarioCuotasMaxCrediPlus(int pnCodAge,  int pnProd);

    @Query("select * from tabla_tarifariomicro where nCodAge=:pnCodAge  and nPretamoIni<=:pnPretamo and nPrestamoFin>=:pnPretamo and nProd=:pnProd")
    List<eTarifarioMicro> ListaTarifarioEmpenio(int pnCodAge,  Double pnPretamo, int pnProd);


    @Query("Delete from tabla_tarifariomicro")
    void TruncateTable();

}
