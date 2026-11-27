package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eKardexpago;

import java.util.List;

@Dao
public interface KardexpagoDAO {

    @Insert
    void insert(eKardexpago Kardexpago);

    @Update
    void update(eKardexpago Kardexpago);

    @Delete
    void delete(eKardexpago Kardexpago);

    @Query("select * from tabla_kardexpagos where upper(cUser)=:psUser and nTipoOper=1 and nEnviCorrecto=1  and nEnviCorrecto=1")
    List<eKardexpago> LIstaPagos(String psUser);

    @Query("select * from tabla_kardexpagos where upper(cUser)=:psUser and nTipoOper=1 and  nEnviado=0 and nEnviCorrecto=0")
    List<eKardexpago> LIstaPagoporenviar(String psUser);

    @Query("select * from tabla_kardexpagos where upper(cUser)=:psUser and nTipoOper=1 and nEnviCorrecto<>1")
    List<eKardexpago> LIstaPagosPorSalir(String psUser);

    @Query("select count(*) from tabla_kardexpagos where upper(cUser)=:psUser and nTipoOper=1 and nEnviCorrecto<>1")
    int NumeroPagosPorSalir(String psUser);

    @Query("select sum(nMonto) from tabla_kardexpagos where upper(cUser)=:psUser and nTipoOper=1")
    Double MontoCobrado(String psUser);

    @Query("select count(*) from tabla_kardexpagos where upper(cUser)=:psUser and nTipoOper=1")
    int NumPagosRealizados(String psUser);


    @Query("select count(*) from tabla_kardexpagos where upper(cUser)=:psUser and nTipoOper=1 and nCodCred=:pnCodcred")
    int NumPagosRealizadosDelCredito(String psUser, int pnCodcred);

    @Query("Delete from tabla_kardexpagos")
    void TruncateTable();

    @Query("Update tabla_kardexpagos set nEnviado=:pnEnviado, cResultado=:pcResultado, nEnviCorrecto=:pnEnvioCorrecto  Where nCodCred=:pnCodCred and nID=:pnID")
    void UpdatePago(int pnCodCred, long  pnID, int pnEnviado, String pcResultado, int pnEnvioCorrecto);

    @Query("Update tabla_kardexpagos set nEnviado=0, nEnviCorrecto=0, cResultado=''  Where nEnviCorrecto<>1")
    void VolverAEnviarTodos();


}
