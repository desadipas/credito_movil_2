package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eSBSHistDet;

import java.util.List;

import static androidx.room.OnConflictStrategy.REPLACE;

@Dao
public interface SBSHistDetDAO {

    @Insert(onConflict = REPLACE)
    void insert(eSBSHistDet SBSHistDet);

    @Update
    void update(eSBSHistDet SBSHistDet);

    @Delete
    void delete(eSBSHistDet SBSHistDet);

    @Query("Delete from tabla_sbshistdet")
    void TruncateTable();

    @Query("select * from tabla_sbshistdet where cDoc=:psDoc ")
    List<eSBSHistDet> ListaSBSHistoricoDet(String psDoc);

    @Query("delete from tabla_sbshistdet where cDoc=:psDoc ")
    void DeleteSBSHistoricoDetDoc(String psDoc);


}
