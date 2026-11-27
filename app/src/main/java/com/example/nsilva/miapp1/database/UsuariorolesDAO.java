package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eUsuarioroles;

import java.util.List;

@Dao
public interface UsuariorolesDAO {

    @Insert
    void insert(eUsuarioroles Usuarioroles);

    @Update
    void update(eUsuarioroles Usuarioroles);

    @Delete
    void delete(eUsuarioroles Usuarioroles);

    @Query("select * from tabla_usuarioroles where upper(cCodUsu)=:psCodUsu")
    List<eUsuarioroles> LIstaUsuarioroles(String psCodUsu);

    @Query("Delete from tabla_usuarioroles")
    void TruncateTable();

    @Query("select count(*) from tabla_usuarioroles where upper(cCodUsu)=:psCodUsu")
    int NumeroRegistros(String psCodUsu);

    @Query("select max(cCodRol) from tabla_usuarioroles where upper(cCodUsu)=:psCodUsu")
    String Maximorol(String psCodUsu);

    @Query("select count(*) from tabla_usuarioroles where upper(cCodUsu)=:psCodUsu and cCodRol=:psCodRol")
    int NumRolExiste(String psCodUsu, String psCodRol);

}
