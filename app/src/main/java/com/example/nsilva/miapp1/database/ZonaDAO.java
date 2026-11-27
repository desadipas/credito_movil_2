package com.example.nsilva.miapp1.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.nsilva.miapp1.entidad.eZona;

import java.util.List;

@Dao
public interface ZonaDAO {

    @Insert
    void insert(eZona Zona);

    @Update
    void update(eZona Zona);

    @Delete
    void delete(eZona Zona);

    @Query("select * from tabla_zonas where substr(cCodZona,1,6)=substr(:psCodZona,1,6) and substr(cCodZona,7,6)<>'000000' order by cNomZona")
    List<eZona> ListaZonas(String psCodZona);

    @Query("select * from tabla_zonas where substr(cCodZona,1,4)=substr(:psCodZona,1,4) and substr(cCodZona,5,2)<>'00' and substr(cCodZona,7,6)='000000'  order by cNomZona")
    List<eZona> ListaDistritos(String psCodZona);


    @Query("select * from tabla_zonas where cCodZona like '__0000000000'  order by cNomZona")
    List<eZona> ListaDepartamentos();

    @Query("select * from tabla_zonas where substr(cCodZona,1,2)=substr(:psCodZona,1,2)  and substr(cCodZona,3,2)<>'00' and substr(cCodZona,5,8)='00000000'  order by cNomZona")
    List<eZona> ListaProvincias(String psCodZona);



    @Query("Delete from tabla_zonas")
    void TruncateTable();



}
