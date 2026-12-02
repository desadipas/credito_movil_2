package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.ePersona;

import java.util.List;

import static androidx.room.OnConflictStrategy.REPLACE;

@Dao
public interface PersonaDAO {

    @Insert(onConflict = REPLACE)
    void insert(ePersona Persona);

    @Update
    void update(ePersona Persona);

    @Delete
    void delete(ePersona Persona);

    @Query("select * from tabla_persona where cdoc=:psDoc")
    List<ePersona> ListaPersona(String psDoc);

    @Query("Delete from tabla_persona")
    void TruncateTable();

    // Registro en línea (nSolicitud 145) correcto
    @Query("update tabla_persona set nPorEnviar=0 where cDoc=:psDoc")
    void MarcarEnviado(String psDoc);


}
