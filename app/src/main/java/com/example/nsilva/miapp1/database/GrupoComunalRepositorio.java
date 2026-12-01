package com.example.nsilva.miapp1.database;

import com.example.nsilva.miapp1.CatalogoCodigos;
import com.example.nsilva.miapp1.clsGrupoComunal;
import com.example.nsilva.miapp1.clsGrupoComunalSocio;
import com.example.nsilva.miapp1.entidad.eGrupoComunal;
import com.example.nsilva.miapp1.entidad.eGrupoComunalCargo;
import com.example.nsilva.miapp1.entidad.eGrupoComunalSocio;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Guarda y lee los grupos comunales (cabecera + socios + cargos) en la BD local.
 * Se llena en sincronizando y se lee en gruposcomunales.
 */
public final class GrupoComunalRepositorio {

    private GrupoComunalRepositorio() {}

    public static void truncar(AppDatabas db) {
        db.GetGrupoComunalSocioDAO().TruncateTable();
        db.GetGrupoComunalCargoDAO().TruncateTable();
        db.GetGrupoComunalDAO().TruncateTable();
    }

    public static void guardar(final AppDatabas db, final List<clsGrupoComunal> grupos, final String user) {
        if (grupos == null) {
            return;
        }
        final Date ahora = new Date();
        db.runInTransaction(new Runnable() {
            @Override
            public void run() {
                for (clsGrupoComunal g : grupos) {
                    if (g == null) {
                        continue;
                    }
                    db.GetGrupoComunalDAO().insert(eGrupoComunal.fromCls(g, user, ahora));

                    if (g.ListaSocios != null && !g.ListaSocios.isEmpty()) {
                        List<eGrupoComunalSocio> socios = new ArrayList<>();
                        for (int i = 0; i < g.ListaSocios.size(); i++) {
                            clsGrupoComunalSocio s = g.ListaSocios.get(i);
                            if (s != null) {
                                socios.add(eGrupoComunalSocio.fromCls(s, g.nIdGrupo, i));
                            }
                        }
                        db.GetGrupoComunalSocioDAO().insertAll(socios);
                    }

                    if (g.ListaCargosSocios != null && !g.ListaCargosSocios.isEmpty()) {
                        List<eGrupoComunalCargo> cargos = new ArrayList<>();
                        for (int i = 0; i < g.ListaCargosSocios.size(); i++) {
                            CatalogoCodigos c = g.ListaCargosSocios.get(i);
                            if (c != null) {
                                cargos.add(eGrupoComunalCargo.fromCls(c, g.nIdGrupo, i));
                            }
                        }
                        db.GetGrupoComunalCargoDAO().insertAll(cargos);
                    }
                }
            }
        });
    }

    public static ArrayList<clsGrupoComunal> leer(AppDatabas db, String user) {
        ArrayList<clsGrupoComunal> lista = new ArrayList<>();
        List<eGrupoComunal> cabeceras = db.GetGrupoComunalDAO().ListaGrupos(user);
        if (cabeceras == null) {
            return lista;
        }
        for (eGrupoComunal e : cabeceras) {
            clsGrupoComunal g = e.toCls();
            for (eGrupoComunalSocio s : db.GetGrupoComunalSocioDAO().ListaPorGrupo(e.nIdGrupo)) {
                g.ListaSocios.add(s.toCls());
            }
            for (eGrupoComunalCargo c : db.GetGrupoComunalCargoDAO().ListaPorGrupo(e.nIdGrupo)) {
                g.ListaCargosSocios.add(c.toCls());
            }
            lista.add(g);
        }
        return lista;
    }
}
