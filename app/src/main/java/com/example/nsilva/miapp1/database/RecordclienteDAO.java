package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eRecordcliente;

import java.util.List;

import static androidx.room.OnConflictStrategy.REPLACE;

@Dao
public interface RecordclienteDAO {

    @Insert(onConflict = REPLACE)
    void insert(eRecordcliente Recordcliente);

    @Update
    void update(eRecordcliente Recordcliente);

    @Delete
    void delete(eRecordcliente Recordcliente);

    @Query("Delete from tabla_recordcliente")
    void TruncateTable();

    @Query("select * from tabla_recordcliente where cDoc=:psDoc ")
    List<eRecordcliente> Listarecordcliente(String psDoc);

    @Query("Delete from tabla_recordcliente where cDoc=:psDoc ")
    void DeleterecordclienteDoc(String psDoc);

}
