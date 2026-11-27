package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eVerificacionCliente;

import java.util.List;

import static androidx.room.OnConflictStrategy.REPLACE;

@Dao
public interface VerificacionClienteDAO {

    @Insert(onConflict = REPLACE)
    void insert(eVerificacionCliente VerificacionCliente);

    @Update
    void update(eVerificacionCliente VerificacionCliente);

    @Delete
    void delete(eVerificacionCliente VerificacionCliente);

    @Query("select * from tabla_verificacioncliente where nCodCred=:pncodcred")
    List<eVerificacionCliente> ListaVerifiacionClienteItem(int pncodcred);

    @Query("select * from tabla_verificacioncliente")
    List<eVerificacionCliente> ListaVerifiacionCliente();

    @Query("select * from tabla_verificacioncliente where nResultado=0")
    List<eVerificacionCliente> ListaVerifiacionClienteXVerificar();

    @Query("select * from tabla_verificacioncliente where nResultado=0 and nHoraReintento<:pnHoraReintento")
    List<eVerificacionCliente> ListaVerifiacionClienteXVerificarLlamada(long pnHoraReintento);

    @Query("select count(*) from tabla_verificacioncliente where nResultado=0 and nHoraReintento<:pnHoraReintento")
    int ListaNumeroVerificPendientes(long pnHoraReintento);

    @Query("select count(*) from tabla_verificacioncliente where nEstado=1")
    int ListaNumeroVerificAtendiendo();


    @Query("Delete from tabla_verificacioncliente")
    void TruncateTable();

    @Query("Delete from tabla_verificacioncliente where nCodCred=:pnCodCred")
    void DeleteCreditos(int pnCodCred);

    @Query("Delete from tabla_verificacioncliente where nResultado=1")
    void DeleteVerificados();

    @Query("Update tabla_verificacioncliente set nEstado=0")
    void LimpiaAtendidos();

    @Query("Update tabla_verificacioncliente  set nHoraReintento=:pnNuevaHora where nCodCred=:pnCodCred")
    void PostPoner(long pnNuevaHora, int pnCodCred);


}
