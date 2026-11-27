package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eDepositos;

import java.util.List;

@Dao
public interface DepositosDAO {

    @Insert
    void insert(eDepositos Depositos);

    @Update
    void update(eDepositos Depositos);

    @Delete
    void delete(eDepositos Depositos);

    @Query("Delete from tabla_depositos")
    void TruncateTable();

    @Query("select * from tabla_depositos where cUser=:psUser")
    List<eDepositos> ListaDepositos(String psUser);

    @Query("select SUM(nMonto) from tabla_depositos where cUser=:psUser")
    double MontoDepositado(String psUser);

}
