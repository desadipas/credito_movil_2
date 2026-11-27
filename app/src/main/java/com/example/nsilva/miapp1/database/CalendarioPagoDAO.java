package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eCalendarioPago;

import java.util.List;

import static androidx.room.OnConflictStrategy.REPLACE;

@Dao
public interface CalendarioPagoDAO {



    @Insert(onConflict = REPLACE)
    void insert(eCalendarioPago calendario);

    @Update
    void update(eCalendarioPago calendario);

    @Delete
    void delete(eCalendarioPago calendario);

    @Query("select * from tabla_Calendario where nCodCred =:pnCodCred")
    List<eCalendarioPago> LIstaCalendario(int pnCodCred);

    @Query("Delete from tabla_Calendario")
    void TruncateTable();

}
