package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eTarifarioAgencia;

import java.util.List;

@Dao
public interface TarifarioagenciaDAO {

    @Insert
    void insert(eTarifarioAgencia TarifarioAgencia);

    @Update
    void update(eTarifarioAgencia TarifarioAgencia);

    @Delete
    void delete(eTarifarioAgencia TarifarioAgencia);

    @Query("select * from tabla_tarifarioagencia where nCodAge=:pnCodAge and nProd=:pnProd ")
    List<eTarifarioAgencia> ListaTarifario(int pnCodAge, int pnProd);

    @Query("Delete from tabla_tarifarioagencia")
    void TruncateTable();


}
