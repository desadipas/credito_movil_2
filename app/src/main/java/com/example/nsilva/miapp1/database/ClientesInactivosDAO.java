package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eClientesInactivos;

import java.util.List;

@Dao
public interface ClientesInactivosDAO {

    @Insert
    void insert(eClientesInactivos ClientesInactivos);

    @Update
    void update(eClientesInactivos ClientesInactivos);

    @Delete
    void delete(eClientesInactivos ClientesInactivos);

    @Query("select * from tabla_clientesinactivos")
    List<eClientesInactivos> ListaClientesInactivos();

    @Query("select * from tabla_clientesinactivos order by dUltFechaCancel DESC")
    List<eClientesInactivos> ListaInactivosporfecha();

    @Query("select * from tabla_clientesinactivos order by cCliente DESC")
    List<eClientesInactivos> Listaporordenalfabetico();


    @Query("Delete from tabla_clientesinactivos")
    void TruncateTable();
}
