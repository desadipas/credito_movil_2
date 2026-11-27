package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eCreditosXDesemb;

import java.util.List;

@Dao
public interface CreditosXDesembDAO {

    @Insert
    void insert(eCreditosXDesemb CreditosXDesemb);

    @Update
    void update(eCreditosXDesemb CreditosXDesemb);

    @Delete
    void delete(eCreditosXDesemb CreditosXDesemb);

    @Query("update tabla_creditospordesemb set cUser=:psUser, nDesembolsado=1 where ncodage=:pnCodage and nCodcred=:pnCodcred")
    void ActualizararaEnvio(String psUser, long pnCodage, long pnCodcred);

    @Query("update tabla_creditospordesemb set nEnviado=1,nEnvioCorrecto=:pnResp, cResultado=:psResp  where cDoc=:psDoc")
    void ActualizarComoEnviado(String psDoc, int pnResp, String psResp);

    @Query("select * from tabla_creditospordesemb where upper(cUser)=:psUser and  nEnviado=0 and nEnvioCorrecto=0 and nDesembolsado=0")
    List<eCreditosXDesemb> LIstaCreditosPorDesembolsar(String psUser);

    @Query("Update tabla_creditospordesemb Set nEstado=0 ")
    void LimpiaAtendidos();

    @Query("select * from tabla_creditospordesemb where nDesembolsado=0 and nHoraReintento<:pnHoraReintento")
    List<eCreditosXDesemb> ListaClienteXDesembolsarLlamada(long pnHoraReintento);

    @Query("select count(*) from tabla_creditospordesemb where nDesembolsado=0 and nHoraReintento<:pnHoraReintento")
    int ListaNumeroDesembolsosPendientes(long pnHoraReintento);

    @Query("select count(*) from tabla_creditospordesemb where nEstado=1")
    int ListaNumeroDesembolsosAtendiendo();

    @Query("Update tabla_creditospordesemb  set nHoraReintento=:pnNuevaHora where nCodCred=:pnCodCred")
    void PostPoner(long pnNuevaHora, long pnCodCred);


    @Query("Delete from tabla_creditospordesemb")
    void TruncateTable();

    @Query("Delete from tabla_creditospordesemb where nCodCred=:pnCodCred")
    void DeleteCredito(long pnCodCred);


    @Query("select * from tabla_creditospordesemb where nEnvioCorrecto=0 and nAnulado=0 and nDesembolsado=1")
    List<eCreditosXDesemb> Listabandejasalida();

    @Query("select count(*) from tabla_creditospordesemb where nEnvioCorrecto=0 and nAnulado=0 and nDesembolsado=1")
    int nNumbandejasalida();

    @Query("update tabla_creditospordesemb set nDesembolsado=0 where cDoc=:psdoc")
    void AnulaSolicitud(String psdoc);

    @Query("select * from tabla_creditospordesemb where nEnviado=1 and nEnvioCorrecto=1")
    List<eCreditosXDesemb> Listabandejaenviados();

    @Query("select * from tabla_creditospordesemb where nEnviado=0 and nEnvioCorrecto=0  and nDesembolsado=1 and nAnulado=0")
    List<eCreditosXDesemb> ListaDesemboslsoPorEnviar();

    @Query("update tabla_creditospordesemb set nEnviado=:pnEstado where cDoc=:psDoc")
    void MarcarEnviado(String psDoc, int pnEstado);

    @Query("update tabla_creditospordesemb set nEnviado=0,cResultado=''  where nEnvioCorrecto=0")
    void VolverAEnviarTodoLoPendiente();


}
