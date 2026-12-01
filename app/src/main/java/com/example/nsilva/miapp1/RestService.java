package com.example.nsilva.miapp1;

import android.content.Context;

import com.example.nsilva.miapp1.entidad.vListaClientesPorVerificarFotos;
import com.example.nsilva.miapp1.service.APICallback;
import com.example.nsilva.miapp1.service.FotoVerificacionAdapter;
import com.example.nsilva.miapp1.service.retrofit.RetrofitCallbackWrapper;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RestService {

    private ClaseGlobal oConfig;
    private Retrofit restAdapter;
    private iNegocio apiservicecatalogocodigos;
    private static final String DATE_FORMAT = "yyyy-MM-dd'T'HH:mm:ss";

    public RestService(){
        this(null);
    }

    /**
     * Con context != null, las fotos de oListaClientesPorVerificarFotos se vuelcan a
     * archivos temporales durante el parseo (ver FotoVerificacionAdapter).
     */
    public RestService(Context context){

        oConfig= new ClaseGlobal();
        GsonBuilder builder = new GsonBuilder()
                .setDateFormat(DATE_FORMAT);
        if (context != null) {
            builder.registerTypeAdapter(vListaClientesPorVerificarFotos.class,
                    new FotoVerificacionAdapter(context));
        }
        Gson gson = builder.create();


        OkHttpClient okHttpClient = new OkHttpClient.Builder()
                .connectTimeout(600, TimeUnit.SECONDS)
                .readTimeout(600, TimeUnit.SECONDS)
                .writeTimeout(600, TimeUnit.SECONDS)
                .build();

        restAdapter = new Retrofit.Builder()
                .baseUrl(oConfig.sURLApi)
                .client(okHttpClient)
                .addConverterFactory(GsonConverterFactory.create(gson))
                .build();


    }

    public iNegocio getServiceNegocio(){
        apiservicecatalogocodigos=restAdapter.create(iNegocio.class);
        return apiservicecatalogocodigos;
    }

    public void getServiceNegocioNew(inNegocio request, APICallback<outNegocio> callback){
        apiservicecatalogocodigos=restAdapter.create(iNegocio.class);
        apiservicecatalogocodigos.PostNegocio( request )
                .enqueue( new RetrofitCallbackWrapper<outNegocio>(callback));
    }


}
