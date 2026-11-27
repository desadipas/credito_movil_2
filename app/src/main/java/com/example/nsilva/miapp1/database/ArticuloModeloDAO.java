package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eArticuloMarcas;
import com.example.nsilva.miapp1.entidad.eArticuloModelo;

import java.util.List;

@Dao
public interface ArticuloModeloDAO {

    @Insert
    void insert(eArticuloModelo ArticuloModelo);

    @Update
    void update(eArticuloModelo ArticuloModelo);

    @Delete
    void delete(eArticuloModelo ArticuloModelo);

    @Query("Delete from tabla_articulomodelos")
    void TruncateTable();

    @Query("select * from tabla_articulomodelos where nCodMarca=:pnCodMarca Order by cNomModelo")
    List<eArticuloModelo> ListaModelos(int pnCodMarca);

    @Query("SELECT * FROM (" +
            "SELECT * from tabla_articulomodelos where nCodMarca=:pnCodMarca) UNION ALL SELECT * from (SELECT 0,99,99,'OTROS','OTROS','',0,0 )")
    List<eArticuloModelo> ListaModelosTodo(int pnCodMarca);

}
