package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eNegocioImagenes;

import java.util.List;

import static androidx.room.OnConflictStrategy.REPLACE;

@Dao
public interface NegocioimagenDAO {

    @Insert(onConflict = REPLACE)
    void insert(eNegocioImagenes Negocioimagenes);

    @Update
    void update(eNegocioImagenes Negocioimagenes);

    @Delete
    void delete(eNegocioImagenes Negocioimagenes);

    @Query("select * from tabla_negocioimagenes where cdoc=:psDoc")
    List<eNegocioImagenes> ListaNegocioImagenes(String psDoc);

    @Query("Delete from tabla_negocioimagenes")
    void TruncateTable();

    @Query("Delete from tabla_negocioimagenes where cDoc=:psDoc")
    void DeleteDocumento(String psDoc);


}
