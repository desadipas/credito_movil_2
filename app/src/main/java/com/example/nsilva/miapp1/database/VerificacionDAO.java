package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eVerificacion;

import java.util.List;

import static androidx.room.OnConflictStrategy.REPLACE;

@Dao
public interface VerificacionDAO {

    @Insert(onConflict = REPLACE)
    void insert(eVerificacion Verificacion);

    @Update
    void update(eVerificacion Verificacion);

    @Delete
    void delete(eVerificacion Verificacion);

    @Query("select * from tabla_verificacion where nVerificado=0")
    List<eVerificacion> ListaVerificaciones();

    @Query("select * from tabla_verificacion where cDoc=:psDoc")
    List<eVerificacion> ListaVerificacionPersona(String psDoc);

    @Query("select * from tabla_verificacion where nEnviado=0 and nEnvioCorrecto=0  and nVerificado=1 and nAnulado=0")
    List<eVerificacion> ListaVerificacionPorEnviar();

    @Query("select * from tabla_verificacion where nEnvioCorrecto=0 and nAnulado=0 and nVerificado=1")
    List<eVerificacion> Listabandejasalida();

    @Query("update tabla_verificacion set nEnvioCorrecto=0 where cDoc=:psDoc and nEnviado=0")
    void VolverAEnviarTodo(String psDoc);

    @Query("update tabla_verificacion set nEnviado=1,nEnvioCorrecto=:pnResp, cResultado=:psResp  where cDoc=:psDoc")
    void ActualizarComoEnviado(String psDoc, int pnResp, String psResp);

    @Query("update tabla_verificacion set nEnviado=:pnEstado where cDoc=:psDoc")
    void MarcarEnviado(String psDoc, int pnEstado);

    @Query("Delete from tabla_verificacion")
    void TruncateTable();

    @Query("update tabla_verificacion set nVerificado=0 where cDoc=:psdoc")
    void AnulaSolicitud(String psdoc);

    @Query("update tabla_verificacion set nEnviado=0,cResultado=''  where nEnvioCorrecto=0")
    void VolverAEnviarTodoLoPendiente();

    @Query("select * from tabla_verificacion where nEnviado=1 and nEnvioCorrecto=1")
    List<eVerificacion> Listabandejaenviados();




}
