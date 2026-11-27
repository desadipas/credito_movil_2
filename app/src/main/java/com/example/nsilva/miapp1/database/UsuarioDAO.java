package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eUsuario;

import java.util.List;

@Dao
public interface UsuarioDAO {

    @Insert
    void insert(eUsuario Usuario);

    @Update
    void update(eUsuario Usuario);

    @Delete
    void delete(eUsuario Usuario);

    @Query("select * from tabla_usuarios where upper(cCodUsu)=:psCodUsu")
    List<eUsuario> LIstaUsuario(String psCodUsu);

    @Query("update tabla_usuarios set nMontoLimiteCob=9999 where upper(cCodUsu)=:psCodUsu")
    void ActualizaLimiteCobranza(String psCodUsu);

    @Query("Delete from tabla_usuarios")
    void TruncateTable();

    @Query("Update tabla_usuarios set nCierre=1 where cCodUsu=:psCodUsu")
    void CierreOperaciones(String psCodUsu);


    @Query("select count(*) from tabla_usuarios where upper(cCodUsu)=:psCodUsu")
    int NumeroRegistros(String psCodUsu);

}
