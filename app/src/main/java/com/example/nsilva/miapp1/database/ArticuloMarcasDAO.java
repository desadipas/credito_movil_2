package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eArticuloMarcas;

import java.util.List;

@Dao
public interface ArticuloMarcasDAO {

    @Insert
    void insert(eArticuloMarcas ArticuloMarcas);

    @Update
    void update(eArticuloMarcas ArticuloMarcas);

    @Delete
    void delete(eArticuloMarcas ArticuloMarcas);

    @Query("Delete from tabla_articulomarcas")
    void TruncateTable();

    @Query("select * from tabla_articulomarcas where nIdFamilia=:pnCodFam Order by cNomMarca")
    List<eArticuloMarcas> ListaMarcas(int pnCodFam);

    @Query("SELECT * FROM (" +
            "SELECT * from tabla_articulomarcas where nIdFamilia=:pnCodFam) UNION ALL SELECT * from (SELECT 0,99,'OTROS',0,0,0 )")
    List<eArticuloMarcas> ListaMarcasTodo(int pnCodFam);

}
