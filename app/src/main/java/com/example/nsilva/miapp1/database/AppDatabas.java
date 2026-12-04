package com.example.nsilva.miapp1.database;

import android.content.Context;

import com.example.nsilva.miapp1.entidad.eAmpliaciones;
import com.example.nsilva.miapp1.entidad.eAprobacion;
import com.example.nsilva.miapp1.entidad.eAprobacionimagenes;
import com.example.nsilva.miapp1.entidad.eArticuloFamilia;
import com.example.nsilva.miapp1.entidad.eArticuloMarcas;
import com.example.nsilva.miapp1.entidad.eArticuloModelo;
import com.example.nsilva.miapp1.entidad.eCalendarioPago;
import com.example.nsilva.miapp1.entidad.eCatalogocodigos;
import com.example.nsilva.miapp1.entidad.eClientesInactivos;
import com.example.nsilva.miapp1.entidad.eCreditosXDesemb;
import com.example.nsilva.miapp1.entidad.eDepositos;
import com.example.nsilva.miapp1.entidad.eKardexpago;
import com.example.nsilva.miapp1.entidad.eNegocio;
import com.example.nsilva.miapp1.entidad.eNegocioConsumo;
import com.example.nsilva.miapp1.entidad.eNegocioEntidades;
import com.example.nsilva.miapp1.entidad.eNegocioImagenes;
import com.example.nsilva.miapp1.entidad.eNegocioRubros;
import com.example.nsilva.miapp1.entidad.ePago;
import com.example.nsilva.miapp1.entidad.eGrupoComunal;
import com.example.nsilva.miapp1.entidad.eGrupoComunalCargo;
import com.example.nsilva.miapp1.entidad.eGrupoComunalSocio;
import com.example.nsilva.miapp1.entidad.ePagogrupalcabecera;
import com.example.nsilva.miapp1.entidad.ePagogrupalcabeceraDetalle;
import com.example.nsilva.miapp1.entidad.ePersona;
import com.example.nsilva.miapp1.entidad.eProductosServ;
import com.example.nsilva.miapp1.entidad.eRecordcliente;
import com.example.nsilva.miapp1.entidad.eSBSHist;
import com.example.nsilva.miapp1.entidad.eSBSHistDet;
import com.example.nsilva.miapp1.entidad.eSolicitud;
import com.example.nsilva.miapp1.entidad.eTarifarioAgencia;
import com.example.nsilva.miapp1.entidad.eTarifarioGrupal;
import com.example.nsilva.miapp1.entidad.eTarifarioMicro;
import com.example.nsilva.miapp1.entidad.eTarifarioMicroJuniorSemanal;
import com.example.nsilva.miapp1.entidad.eTarifarioMicroSemanal;
import com.example.nsilva.miapp1.entidad.eTasacion;
import com.example.nsilva.miapp1.entidad.eTasacionimagenes;
import com.example.nsilva.miapp1.entidad.eUsuario;
import com.example.nsilva.miapp1.entidad.eUsuarioroles;
import com.example.nsilva.miapp1.entidad.eVarnegocio;
import com.example.nsilva.miapp1.entidad.eVerificacion;
import com.example.nsilva.miapp1.entidad.eVerificacionCliente;
import com.example.nsilva.miapp1.entidad.eVerificacionClienteImagenes;
import com.example.nsilva.miapp1.entidad.eVerificacionFotos;
import com.example.nsilva.miapp1.entidad.eVerificacionReferencia;
import com.example.nsilva.miapp1.entidad.eZona;
import com.example.nsilva.miapp1.entidad.eDatosTemporal;
import com.example.nsilva.miapp1.entidad.eDatosTemporalFotos;
import com.example.nsilva.miapp1.entidad.eGestoresCobranza;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

@Database(entities = {eGestoresCobranza.class, eTarifarioMicroJuniorSemanal.class, eTarifarioMicroSemanal.class, eSBSHistDet.class, eSBSHist.class, eRecordcliente.class, eAprobacionimagenes.class, eAprobacion.class, eVerificacionCliente.class,  eVerificacionClienteImagenes.class,  eAmpliaciones.class, ePago.class, eCalendarioPago.class, eCatalogocodigos.class, eKardexpago.class, eUsuario.class, eUsuarioroles.class, ePersona.class, eNegocio.class, eNegocioImagenes.class, eZona.class, eSolicitud.class, eTarifarioAgencia.class, eNegocioConsumo.class, eVerificacion.class, eVerificacionFotos.class, eClientesInactivos.class, eCreditosXDesemb.class, eArticuloFamilia.class, eArticuloMarcas.class, eArticuloModelo.class, eTasacion.class, eTasacionimagenes.class, eDepositos.class, eTarifarioMicro.class, eTarifarioGrupal.class, ePagogrupalcabecera.class, ePagogrupalcabeceraDetalle.class, eProductosServ.class, eVerificacionReferencia.class, eVarnegocio.class, eNegocioRubros.class, eNegocioEntidades.class, eDatosTemporal.class, eDatosTemporalFotos.class, eGrupoComunal.class, eGrupoComunalSocio.class, eGrupoComunalCargo.class},version = 56, exportSchema = true)
public abstract class AppDatabas extends RoomDatabase {

    private static AppDatabas instance;

    // Apellido materno y apellido de casado(a) en tabla_persona (conserva los datos locales)
    static final Migration MIGRATION_55_56 = new Migration(55, 56) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            database.execSQL("ALTER TABLE tabla_persona ADD COLUMN cApeMaterno TEXT");
            database.execSQL("ALTER TABLE tabla_persona ADD COLUMN cApeCasado TEXT");
        }
    };

    // Grupos comunales offline: cabecera + socios + cargos (descargados en sincronizando)
    static final Migration MIGRATION_54_55 = new Migration(54, 55) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            // SQL = el que genera Room (AppDatabas_Impl.createAllTables)
            database.execSQL("CREATE TABLE IF NOT EXISTS `tabla_grupocomunal` (`nIdGrupo` INTEGER NOT NULL, `cNombre` TEXT, `sNomAge` TEXT, `sCodUsuCob` TEXT, `cLugarProxReunion` TEXT, `dFechaReunion` INTEGER, `nNumSocios` INTEGER NOT NULL, `cNomEstado` TEXT, `nCodEstado` INTEGER NOT NULL, `nNumCiclo` INTEGER NOT NULL, `cDNISocio` TEXT, `nDiasAtraso` INTEGER NOT NULL, `dFecVenc` INTEGER, `nNumCuotas` INTEGER NOT NULL, `nFormaPago` INTEGER NOT NULL, `cUser` TEXT, `dFechareg` INTEGER, PRIMARY KEY(`nIdGrupo`))");
            database.execSQL("CREATE TABLE IF NOT EXISTS `tabla_grupocomunalsocio` (`nID` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `nIdGrupo` INTEGER NOT NULL, `nOrden` INTEGER NOT NULL, `cDNI` TEXT, `cApellidos` TEXT, `cNombres` TEXT, `nMontoAhorroProgramado` REAL, `cCodCargo` TEXT, `nCodCred` INTEGER NOT NULL, `nCodAge` INTEGER NOT NULL, `nMontoPrestamo` REAL, `sCuotas` TEXT, `nNumCuotas` INTEGER NOT NULL, `nNroCuotaMin` INTEGER NOT NULL, `nMontoCuota` REAL, `dFecVenc` INTEGER, `nDiasAtraso` INTEGER NOT NULL, `cEstado` TEXT, `nSaldoK` REAL, `cNomCargo` TEXT, `nCodEstado` INTEGER NOT NULL)");
            database.execSQL("CREATE INDEX IF NOT EXISTS `index_tabla_grupocomunalsocio_nIdGrupo` ON `tabla_grupocomunalsocio` (`nIdGrupo`)");
            database.execSQL("CREATE TABLE IF NOT EXISTS `tabla_grupocomunalcargo` (`nID` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `nIdGrupo` INTEGER NOT NULL, `nOrden` INTEGER NOT NULL, `nCodigo` INTEGER NOT NULL, `cDescripcion` TEXT, `cValor` TEXT)");
            database.execSQL("CREATE INDEX IF NOT EXISTS `index_tabla_grupocomunalcargo_nIdGrupo` ON `tabla_grupocomunalcargo` (`nIdGrupo`)");
        }
    };

    // Tablas DatosTemporal y DatosTemporalFotos (fotos y coordenadas temporales por documento)
    static final Migration MIGRATION_52_53 = new Migration(52, 53) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            // SQL = el que genera Room (AppDatabas_Impl.createAllTables)
            database.execSQL("CREATE TABLE IF NOT EXISTS `DatosTemporal` (`cDoc` TEXT NOT NULL, `nLatitud` REAL, `nLongitud` REAL, `nLatitudDomi` REAL, `nLongitudDomi` REAL, `dFechareg` INTEGER, `cUser` TEXT, PRIMARY KEY(`cDoc`))");
            database.execSQL("CREATE TABLE IF NOT EXISTS `DatosTemporalFotos` (`nID` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `cDoc` TEXT, `cCodTipo` TEXT, `cNomTipo` TEXT, `nImagen` TEXT, `cRutaImagen` TEXT, `dFechareg` INTEGER)");
        }
    };

    // Geolocalización del domicilio en tabla_negocio (conserva los datos locales)
    static final Migration MIGRATION_51_52 = new Migration(51, 52) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            database.execSQL("ALTER TABLE tabla_negocio ADD COLUMN nLatitudDomi REAL");
            database.execSQL("ALTER TABLE tabla_negocio ADD COLUMN nLongitudDomi REAL");
        }
    };

    public abstract GestoresCobranzaDAO GetGestoresCobranzaDAO();
    public abstract ProductosServDAO GetProductosServDAO();
    public abstract PagogrupalcabeceraDetalleDAO GetPagogrupalcabeceraDetalleDAO();
    public abstract PagogrupalcabDAO GetPagogrupalcabDAO();
    public abstract TarifarioMicroJuniorSemanalDAO GetTarifarioMicroJuniorSemanalDAO();
    public abstract TarifarioMicroSemanalDAO GetTarifarioMicroSemanalDAO();
    public abstract SBSHistDetDAO GetSBSHistDetDAO();
    public abstract SBSHistDAO GetSBSHistDAO();
    public abstract RecordclienteDAO GetRecordclienteDAO();
    public abstract AprobacionimagenesDAO GetAprobacionimagenesDAO();
    public abstract AprobacionDAO GetAprobacionDAO();
    public abstract VerificacionClienteImagenesDAO GetVerificacionClienteImagenesDAO();
    public abstract VerificacionClienteDAO GetVerificacionClienteDAO();
    public abstract AmpliacionesDAO GetAmpliacionesDAO();
    public abstract PagoCreditoDAO GetPagoDAO();
    public abstract CalendarioPagoDAO GetCalendarioPagoDAO();
    public abstract UsuarioDAO GetUsuarioDAO();
    public abstract UsuariorolesDAO GetUsuariorolesDAO();
    public abstract CatalogocodigosDAO GetCatalogocodigosDAO();
    public abstract KardexpagoDAO GetKardexpagoDAO();
    public abstract PersonaDAO GetPersonaDAO();
    public abstract NegocioDAO GetNegocioDAO();
    public abstract NegocioimagenDAO GetNegocioimagenDAO();
    public abstract ZonaDAO GetZonaDAO();
    public abstract SolicitudDAO GetSolicitudDAO();
    public abstract TarifarioagenciaDAO GetTarifarioagenciaDAO();
    public abstract NegocioconsumoDAO GetNegocioconsumoDAO();
    public abstract VerificacionDAO GetVerificacionDAO();
    public abstract VerificacionFotosDAO GetVerificacionFotosDAO();
    public abstract CreditosXDesembDAO GetCreditosXDesembDAO();
    public abstract ClientesInactivosDAO GetClientesInactivosDAO();
    public abstract ArticulofamiliaDAO GetArticulofamiliaDAO();
    public abstract ArticuloMarcasDAO GetArticuloMarcasDAO();
    public abstract ArticuloModeloDAO GetArticuloModeloDAO();
    public abstract TasacionDAO GetTasacionDAO();
    public abstract TasacionimagenesDAO GetTasacionimagenesDAO();
    public abstract DepositosDAO GetDepositosDAO();
    public abstract TarifariomicroDAO GetTarifariomicroDAO();
    public abstract TarifarioGrupalDAO GetTarifarioGrupalDAO();
    public abstract VerificacionReferenciaDAO GetVerificacionReferenciaDAO();
    public abstract VarNegocioDAO GetVarnegocioDAO();
    public abstract NegocioRubrosDAO GetNegociosRubrosDAO();
    public abstract NegocioEntidadesDAO GetNegociosEntidadesDAO();
    public abstract DatosTemporalDAO GetDatosTemporalDAO();
    public abstract DatosTemporalFotosDAO GetDatosTemporalFotosDAO();
    public abstract GrupoComunalDAO GetGrupoComunalDAO();
    public abstract GrupoComunalSocioDAO GetGrupoComunalSocioDAO();
    public abstract GrupoComunalCargoDAO GetGrupoComunalCargoDAO();

    public static synchronized AppDatabas getIntance(Context context){

        if (instance == null){

            instance = Room.databaseBuilder(context.getApplicationContext(),AppDatabas.class,
                    "bd_Negocio")
                    .allowMainThreadQueries()
                    .addMigrations(MIGRATION_51_52, MIGRATION_52_53, MIGRATION_54_55, MIGRATION_55_56)
                    .fallbackToDestructiveMigration()
                    .build();
        }

        return instance;
    }


}
