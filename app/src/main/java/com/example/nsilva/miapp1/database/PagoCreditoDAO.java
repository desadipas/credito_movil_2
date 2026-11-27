package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.TypeConverters;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.DateConverter;
import com.example.nsilva.miapp1.entidad.ePago;

import java.util.Date;
import java.util.List;

import static androidx.room.OnConflictStrategy.REPLACE;


@Dao
public interface PagoCreditoDAO {

    @Insert(onConflict = REPLACE)
    void insert(ePago Pago);

    @Update
    void update(ePago Pago);

    @Query("update tabla_pagos set cNomcliente=:psNomcliente, nNroProxCuota=:pnNroProxCuota, dFechaVenc=:pdFechaVenc, UltFecCob=:pUltFecCob, nDeudaAtrasada=:pnDeudaAtrasada, nDiasAtraso=:pnDiasAtraso, nMontoCancelaCredito=:pnMontoCancelaCredito, bPagadoHoy=:pbPagadoHoy  where nCodCred=:pncodcred")
    void updatepago(String psNomcliente, int pncodcred, int pnNroProxCuota, long pdFechaVenc, long pUltFecCob, Double pnDeudaAtrasada, int pnDiasAtraso,Double pnMontoCancelaCredito, boolean pbPagadoHoy);

    @Delete
    void delete(ePago Pago);

    @Query("select SUM(nMontoCancelaCuota) from tabla_pagos where nIDGrupo=:nIDGrupo")
    Double MontoPagoLoteGrupo(int nIDGrupo);

    @Query("select MAX(nDiasAtraso) from tabla_pagos where nIDGrupo=:nIDGrupo")
    int DiasAtrasoMaximo(int nIDGrupo);

    @TypeConverters(DateConverter.class)
    @Query("select MIN(dFechaVenc) from tabla_pagos where nIDGrupo=:nIDGrupo")
    Date FechaVencMinima(int nIDGrupo);

    @Query("select * from tabla_pagos where nIDGrupo=:nIDGrupo and nDiasAtraso>=:nDiasAtrasIni and  nDiasAtraso<=:nDiasAtrasFin")
    List<ePago> LIstaPagosGrupo(int nIDGrupo,int nDiasAtrasIni,int nDiasAtrasFin);

    @Query("select * from tabla_pagos where nIDGrupo=:nIDGrupo ")
    List<ePago> LIstaPagosGrupoGeneral(int nIDGrupo);

    @Query("select * from tabla_pagos where nDiasAtraso>=:nDiasAtrasIni and  nDiasAtraso<=:nDiasAtrasFin")
    List<ePago> LIstaPagos(int nDiasAtrasIni,int nDiasAtrasFin);

    @Query("select * from tabla_pagos ")
    List<ePago> LIstaPagosMenu();


    @Query("select * from tabla_pagos where nCodCred=:pnCodCred")
    List<ePago> ListaPagosDeCredito(int pnCodCred);

    @Query("select * from tabla_pagos where cDoc=:psDoc")
    List<ePago> ListaPagosDeCliente(String psDoc);


    @Query("select * from tabla_pagos where cNomcliente like :psNomCliente and nIDGrupo=:nIDGrupo")
    List<ePago> LIstaPagosFiltradoGrupo(String psNomCliente, int nIDGrupo);

    @Query("select * from tabla_pagos where cNomcliente like :psNomCliente")
    List<ePago> LIstaPagosFiltrado(String psNomCliente);

    @Query("select * from tabla_pagos where bPagadoHoy = 0 and nIDGrupo=:nIDGrupo  and nDiasAtraso>=:nDiasAtrasIni and  nDiasAtraso<=:nDiasAtrasFin")
    List<ePago> LIstaPagosFaltanAmortizarGrupo(int nIDGrupo,int nDiasAtrasIni,int nDiasAtrasFin);

    @Query("select * from tabla_pagos where bPagadoHoy = 0 and nDiasAtraso>=:nDiasAtrasIni and  nDiasAtraso<=:nDiasAtrasFin")
    List<ePago> LIstaPagosFaltanAmortizar(int nDiasAtrasIni,int nDiasAtrasFin);

    @Query("Delete from tabla_pagos")
    void TruncateTable();

    @Query("select count(nCodCred) from tabla_pagos")
    int NumeroCreditostotales();

    @Query("select count(nCodCred) from tabla_pagos where bPagadoHoy=1")
    int Numerocreditospagados();

    @Query("select count(nCodCred) from tabla_pagos where bPagadoHoy=0")
    int NumerocreditosxCobrar();


    @Query("select count(nCodCred) from tabla_pagos where nPorAmpliar=1")
    int Numerocreditosporampliar();

    @Query("select count(nCodCred) from tabla_pagos where nAmpliado=1")
    int Numerocreditosampliados();


}
