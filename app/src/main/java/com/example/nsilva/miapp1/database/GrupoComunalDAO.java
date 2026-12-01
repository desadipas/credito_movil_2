package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.nsilva.miapp1.entidad.eGrupoComunal;

import java.util.List;

import static androidx.room.OnConflictStrategy.REPLACE;

@Dao
public interface GrupoComunalDAO {

    @Insert(onConflict = REPLACE)
    void insert(eGrupoComunal grupo);

    @Query("select * from tabla_grupocomunal where cUser = :user order by cNombre")
    List<eGrupoComunal> ListaGrupos(String user);

    @Query("Delete from tabla_grupocomunal")
    void TruncateTable();

}
