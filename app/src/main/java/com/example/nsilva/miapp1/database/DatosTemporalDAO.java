package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.nsilva.miapp1.entidad.eDatosTemporal;

import java.util.List;

import static androidx.room.OnConflictStrategy.REPLACE;

@Dao
public interface DatosTemporalDAO {

    @Insert(onConflict = REPLACE)
    void insert(eDatosTemporal datosTemporal);

    @Query("select * from DatosTemporal where cDoc=:psDoc")
    List<eDatosTemporal> GetPorDoc(String psDoc);

    @Query("Delete from DatosTemporal where cDoc=:psDoc")
    void DeleteDocumento(String psDoc);

    @Query("Delete from DatosTemporal")
    void TruncateTable();

}
