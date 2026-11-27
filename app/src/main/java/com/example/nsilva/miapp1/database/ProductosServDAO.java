package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eProductosServ;

import java.util.List;

import static androidx.room.OnConflictStrategy.REPLACE;
@Dao
public interface ProductosServDAO {

    @Insert(onConflict = REPLACE)
    void insert(eProductosServ ProductosServ);

    @Update
    void update(eProductosServ ProductosServ);

    @Delete
    void delete(eProductosServ ProductosServ);

    @Query("select * from tabla_productoserv where cDoc=:psDoc")
    List<eProductosServ> ListaProductoServicios(String psDoc);

    @Query("Delete from tabla_productoserv")
    void TruncateTable();

    @Query("Delete from tabla_productoserv where cDoc=:psDoc")
    void EliminaProductosServicios(String psDoc);

}
