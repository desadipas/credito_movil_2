package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eAprobacion;

import java.util.List;

@Dao
public interface AprobacionDAO {

    @Insert
    void insert(eAprobacion Aprobacion);

    @Update
    void update(eAprobacion Aprobacion);

    @Delete
    void delete(eAprobacion Aprobacion);

    @Query("Delete from tabla_aprobaciones")
    void TruncateTable();

    @Query("select * from tabla_aprobaciones where nGrupo = 0") // mdipas 2024
    List<eAprobacion> ListaAprobaciones();

    @Query("select * from tabla_aprobaciones where cDoc=:psDoc")
    List<eAprobacion> ListaAprobacionesXDoc(String psDoc);

    @Query("delete from tabla_aprobaciones where cDoc=:psDoc ")
    void DeleteDocumento(String psDoc);

    @Query("Update tabla_aprobaciones Set nEstado=0 ")
    void LimpiaAtendidos();


    @Query("select * from tabla_aprobaciones where nResultado=0")
    List<eAprobacion> ListaClienteXAprobar();

    @Query("select * from tabla_aprobaciones where nResultado=0 and nHoraReintento<:pnHoraReintento")
    List<eAprobacion> ListaClienteXAprobarLlamada(long pnHoraReintento);

    @Query("select count(*) from tabla_aprobaciones where nResultado=0 and nHoraReintento<:pnHoraReintento")
    int ListaNumeroAprobacionesPendientes(long pnHoraReintento);

    @Query("select MIN(nHoraReintento) from tabla_aprobaciones where nResultado=0 and nHoraReintento>0")
    int MinimoTiempoPostpuestoPendientes();

    @Query("select count(*) from tabla_aprobaciones where nEstado=1")
    int ListaNumeroAprobacionesAtendiendo();

    @Query("Update tabla_aprobaciones  set nHoraReintento=:pnNuevaHora where cDoc=:sDoc")
    void PostPoner(long pnNuevaHora, String sDoc);

    @Query("Update tabla_aprobaciones  set nVerificacion=:pnVerificacion where cDoc=:sDoc")
    void ActualizaVerificacion(int pnVerificacion, String sDoc);

    @Query("select * from tabla_aprobaciones where nGrupo =:pnGrupo")
    List<eAprobacion> ListaAprobaciones(int pnGrupo);

}
