package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eSBSHist;

import java.util.List;

import static androidx.room.OnConflictStrategy.REPLACE;

@Dao
public interface SBSHistDAO {

    @Insert(onConflict = REPLACE)
    void insert(eSBSHist SBSHist);

    @Update
    void update(eSBSHist SBSHist);

    @Delete
    void delete(eSBSHist SBSHist);

    @Query("Delete from tabla_sbshist")
    void TruncateTable();

    @Query("select * from tabla_sbshist where cDoc=:psDoc order by Fec_rep desc ")
    List<eSBSHist> ListaSBSHistorico(String psDoc);

    @Query("delete from tabla_sbshist where cDoc=:psDoc ")
    void DeleteSBSHistoricoDoc(String psDoc);

}
