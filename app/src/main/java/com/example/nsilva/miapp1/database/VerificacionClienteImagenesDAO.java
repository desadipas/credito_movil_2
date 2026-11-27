package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eVerificacionClienteImagenes;

import java.util.List;

import static androidx.room.OnConflictStrategy.REPLACE;

@Dao
public interface VerificacionClienteImagenesDAO {

    @Insert(onConflict = REPLACE)
    void insert(eVerificacionClienteImagenes VerificacionClienteImagenes);

    @Update
    void update(eVerificacionClienteImagenes VerificacionClienteImagenes);

    @Delete
    void delete(eVerificacionClienteImagenes VerificacionClienteImagenes);

    @Query("select * from tabla_verificacionclienteimagenes where nCodCred=:pnCodCred")
    List<eVerificacionClienteImagenes> ListaVerifiacionClienteimagenesTodas(int pnCodCred);

    @Query("select * from tabla_verificacionclienteimagenes where nCodCred=:pnCodCred and cTipo='NE0'")
    List<eVerificacionClienteImagenes> ListaVerifiacionClienteimagenes(int pnCodCred);

    @Query("select * from tabla_verificacionclienteimagenes where nCodCred=:pncodcred and cTipo='VEN'")
    List<eVerificacionClienteImagenes> ListaVerifiacionClienteNegocio(int pncodcred);

    @Query("select * from tabla_verificacionclienteimagenes where nCodCred=:pncodcred and cTipo='VED'")
    List<eVerificacionClienteImagenes> ListaVerifiacionClienteDomicilio(int pncodcred);

    @Query("select * from tabla_verificacionclienteimagenes where nCodCred=:pnCodCred and cTipo<>'NE0'")
    List<eVerificacionClienteImagenes> ListaVerifiacionClienteimagenesRegistradas(int pnCodCred);


    @Query("Delete from tabla_verificacionclienteimagenes")
    void TruncateTable();

    @Query("Delete from tabla_verificacionclienteimagenes where nCodCred=:pnCodCred")
    void DeleteCreditos(int pnCodCred);


}
