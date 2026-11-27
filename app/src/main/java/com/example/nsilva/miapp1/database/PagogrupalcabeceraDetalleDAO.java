package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.ePagogrupalcabeceraDetalle;

import java.util.List;

import static androidx.room.OnConflictStrategy.REPLACE;

@Dao
public interface PagogrupalcabeceraDetalleDAO {

    @Insert(onConflict = REPLACE)
    void insert(ePagogrupalcabeceraDetalle PagogrupalcabeceraDetalle);

    @Update
    void update(ePagogrupalcabeceraDetalle PagogrupalcabeceraDetalle);

    @Delete
    void delete(ePagogrupalcabeceraDetalle PagogrupalcabeceraDetalle);

    @Query("select * from tabla_pagogrupalcabeceradetalle where nID=:nID ")
    List<ePagogrupalcabeceraDetalle> ListaCreditos(long nID);

    @Query("Delete from tabla_pagogrupalcabeceradetalle")
    void TruncateTable();

    @Query("Update  tabla_pagogrupalcabeceradetalle set nMontoPago=:pnMontoPago where nID=:pnID and nCodCred=:pnCodCred ")
    void UpdateMontoAPagar(int pnID, int pnCodCred, Double pnMontoPago);

    @Query("Update  tabla_pagogrupalcabeceradetalle set nPagoConfirmado=:pnPagoConfirmado where nID=:pnID and nCodCred=:pnCodCred ")
    void UpdateConfirmarPago(int pnID, int pnCodCred, int pnPagoConfirmado);

}
