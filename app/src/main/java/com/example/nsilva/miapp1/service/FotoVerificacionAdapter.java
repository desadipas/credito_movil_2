package com.example.nsilva.miapp1.service;

import android.content.Context;

import com.example.nsilva.miapp1.entidad.vListaClientesPorVerificarFotos;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.UUID;

/**
 * Deserializa vListaClientesPorVerificarFotos volcando la foto Base64 (nFoto) a un
 * archivo temporal en vez de mantenerla en memoria. Evita el OutOfMemoryError al
 * sincronizar cuando la respuesta trae muchas fotos.
 */
public class FotoVerificacionAdapter extends TypeAdapter<vListaClientesPorVerificarFotos> {

    private static final String DIR_FOTOS = "sync_fotos";
    private static final Charset UTF8 = Charset.forName("UTF-8");

    private final File dir;

    public FotoVerificacionAdapter(Context context) {
        this.dir = getDir(context);
    }

    public static File getDir(Context context) {
        return new File(context.getApplicationContext().getCacheDir(), DIR_FOTOS);
    }

    /** Borra los archivos temporales que hayan quedado de sincronizaciones anteriores. */
    public static void limpiar(Context context) {
        File d = getDir(context);
        File[] files = d.listFiles();
        if (files != null) {
            for (File f : files) {
                //noinspection ResultOfMethodCallIgnored
                f.delete();
            }
        }
    }

    /** Lee el contenido de un archivo temporal de foto. */
    public static String leer(String ruta) throws IOException {
        File f = new File(ruta);
        StringBuilder sb = new StringBuilder((int) Math.max(16, f.length()));
        BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(f), UTF8));
        try {
            char[] buf = new char[8192];
            int n;
            while ((n = br.read(buf)) != -1) {
                sb.append(buf, 0, n);
            }
        } finally {
            br.close();
        }
        return sb.toString();
    }

    @Override
    public vListaClientesPorVerificarFotos read(JsonReader in) throws IOException {
        if (in.peek() == JsonToken.NULL) {
            in.nextNull();
            return null;
        }
        vListaClientesPorVerificarFotos o = new vListaClientesPorVerificarFotos();
        in.beginObject();
        while (in.hasNext()) {
            String name = in.nextName();
            if (in.peek() == JsonToken.NULL) {
                in.nextNull();
                continue;
            }
            switch (name) {
                case "cDoc":
                    o.cDoc = in.nextString();
                    break;
                case "nCodEval":
                    o.nCodEval = in.nextInt();
                    break;
                case "nFoto":
                    o.cRutaTemp = guardar(in.nextString());
                    o.nFoto = null;
                    break;
                default:
                    in.skipValue();
            }
        }
        in.endObject();
        return o;
    }

    private String guardar(String foto) throws IOException {
        if (!dir.exists() && !dir.mkdirs()) {
            throw new IOException("No se pudo crear " + dir.getAbsolutePath());
        }
        File f = new File(dir, UUID.randomUUID().toString() + ".b64");
        Writer w = new OutputStreamWriter(new FileOutputStream(f), UTF8);
        try {
            w.write(foto);
        } finally {
            w.close();
        }
        return f.getAbsolutePath();
    }

    @Override
    public void write(JsonWriter out, vListaClientesPorVerificarFotos value) throws IOException {
        if (value == null) {
            out.nullValue();
            return;
        }
        out.beginObject();
        out.name("cDoc").value(value.cDoc);
        out.name("nCodEval").value(value.nCodEval);
        out.name("nFoto").value(value.nFoto);
        out.endObject();
    }
}
