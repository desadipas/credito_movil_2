package com.example.nsilva.miapp1.database;

import com.example.nsilva.miapp1.entidad.eVerificacionReferencia;

import java.util.List;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import static androidx.room.OnConflictStrategy.REPLACE;

@Dao
public interface VerificacionReferenciaDAO {
    @Insert(onConflict = REPLACE)
    void insert(eVerificacionReferencia VerificacionReferencia);

    @Insert(onConflict = REPLACE)
    void insertList(List<eVerificacionReferencia> VerificacionReferencia);

    @Update
    void update(eVerificacionReferencia VerificacionReferencia);

    @Delete
    void delete(eVerificacionReferencia VerificacionReferencia);

    @Query("select * from tabla_verificacionreferencia where nCodCred=:pncodcred")
    List<eVerificacionReferencia> ListaVerifiacionReferenciaItem(int pncodcred);

    @Query("select * from tabla_verificacionreferencia")
    List<eVerificacionReferencia> ListaVerifiacionReferencia();

    @Query("Delete from tabla_verificacionreferencia")
    void TruncateTable();

    @Query("Delete from tabla_verificacionreferencia where nCodCred=:pnCodCred")
    void DeleteCreditos(int pnCodCred);

}
