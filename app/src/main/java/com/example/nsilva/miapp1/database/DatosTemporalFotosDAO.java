package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.nsilva.miapp1.entidad.eDatosTemporalFotos;

import java.util.List;

import static androidx.room.OnConflictStrategy.REPLACE;

@Dao
public interface DatosTemporalFotosDAO {

    @Insert(onConflict = REPLACE)
    void insert(eDatosTemporalFotos foto);

    @Query("select * from DatosTemporalFotos where cDoc=:psDoc order by nID")
    List<eDatosTemporalFotos> ListaFotos(String psDoc);

    @Query("Delete from DatosTemporalFotos where cDoc=:psDoc")
    void DeleteDocumento(String psDoc);

    @Query("Delete from DatosTemporalFotos")
    void TruncateTable();

}
