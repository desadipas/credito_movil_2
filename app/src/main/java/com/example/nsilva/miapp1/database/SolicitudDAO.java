package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eSolicitud;

import java.util.List;

import static androidx.room.OnConflictStrategy.REPLACE;

@Dao
public interface SolicitudDAO {


    @Insert(onConflict = REPLACE)
    void insert(eSolicitud Solicitud);

    @Update
    void update(eSolicitud Solicitud);

    @Delete
    void delete(eSolicitud Solicitud);

    @Query("Delete  from tabla_solicitud where cDoc=:psDoc")
    void DeleteDocumento(String psDoc);


    @Query("Delete  from tabla_solicitud")
    void Truncatetable();

    @Query("update tabla_solicitud set nAnulado=1 where cDoc=:psdoc")
    void AnulaSolicitud(String psdoc);

    @Query("select * from tabla_solicitud")
    List<eSolicitud> LIstaPagos();

    @Query("select * from tabla_solicitud where nEnvioCorrecto=0 and nAnulado=0")
    List<eSolicitud> Listabandejasalida();

    @Query("select * from tabla_solicitud where nEnviado=1 and nEnvioCorrecto=1")
    List<eSolicitud> Listabandejaenviados();

    @Query("select * from tabla_solicitud where cDoc=:psDoc")
    List<eSolicitud> ListaSolicitud(String psDoc);

    @Query("select * from tabla_solicitud where nEnviado=0 and nEnvioCorrecto=0 and nAnulado=0")
    List<eSolicitud> ListaRegistrosporenviarTodas();

    @Query("select * from tabla_solicitud where nEnviado=0 and nEnvioCorrecto=0 and nProd=3 and nAnulado=0")
    List<eSolicitud> ListaRegistrosporenviarPyme();

    @Query("select * from tabla_solicitud where nEnviado=0 and nEnvioCorrecto=0 and nProd=4 and nAnulado=0")
    List<eSolicitud> ListaRegistrosporenviarConsumo();

    @Query("select * from tabla_solicitud where nEnviado=0 and nEnvioCorrecto=0 and nProd=5 and nAnulado=0")
    List<eSolicitud> ListaRegistrosporenviarempenio();

    @Query("update tabla_solicitud set nEnviado=1,nEnvioCorrecto=:pnResp, cResultado=:psResp  where cDoc=:psDoc")
    void ActualizarComoEnviado(String psDoc, int pnResp, String psResp);

    @Query("update tabla_solicitud set nEnviado=:pnEstado where cDoc=:psDoc")
    void MarcarEnviado(String psDoc, int pnEstado);


    @Query("update tabla_solicitud set nEnviado=0,cResultado=''  where nEnvioCorrecto=0")
    void VolverAEnviarTodoLoPendiente();


}
