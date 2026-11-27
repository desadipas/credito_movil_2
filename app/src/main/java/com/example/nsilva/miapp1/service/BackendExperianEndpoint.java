package com.example.nsilva.miapp1.service;

import com.example.nsilva.miapp1.ClaseGlobal;
import com.example.nsilva.miapp1.model.response.ResponseExperian;
import com.example.nsilva.miapp1.model.response.ResponseHistorial;
import com.example.nsilva.miapp1.model.response.ResponseToken;
import com.example.nsilva.miapp1.model.response.request.DocumentoClienteRequest;
import com.example.nsilva.miapp1.model.response.request.TokenRequest;
import com.example.nsilva.miapp1.service.retrofit.BackendExperianService;
import com.example.nsilva.miapp1.service.retrofit.RetrofitCallbackWrapperExperian;

import java.io.IOException;

import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public final class BackendExperianEndpoint {
    private static final BackendExperianEndpoint sInstance = new BackendExperianEndpoint();
    private Retrofit retrofit;
    private BackendExperianService backendExperianService;
    private BackendExperianEndpoint() {
        HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
        loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        //loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.HEADERS);

        OkHttpClient client = new OkHttpClient.Builder()
                .addInterceptor(loggingInterceptor)
                .build();

        retrofit = new Retrofit.Builder()
                .baseUrl( ClaseGlobal.IP_EXPERIAN + "/")
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        backendExperianService = retrofit.create(BackendExperianService.class);
    }

    public static BackendExperianEndpoint get() {
        return sInstance;
    }

    private static class HeaderInterceptor implements Interceptor {
        @Override
        public okhttp3.Response intercept(Chain chain) throws IOException {
            Request request = chain.request().newBuilder()
                    .addHeader("Authorization", "AppConfig.getHashSoftware()")
                    .build();
            return chain.proceed(request);
        }
    }

    public void getToken(APICallbackE<ResponseToken> callback, TokenRequest request){
        /*TokenRequest request = new TokenRequest();
        request.setPassword(ClaseGlobal.passwordToken);
        request.setUsername(ClaseGlobal.usernameToken);*/
        backendExperianService.getToken( ClaseGlobal.Content, ClaseGlobal.Client_id, ClaseGlobal.Client_secret, request)
                .enqueue(new RetrofitCallbackWrapperExperian<>(callback));
    }

    public void getHistory(DocumentoClienteRequest request, String token, APICallbackE<ResponseHistorial> callback){
        backendExperianService.getHistory( "Bearer " + token, ClaseGlobal.Content, ClaseGlobal.usernameToken,
                ClaseGlobal.Gx_Key,ClaseGlobal.Gx_usuario, ClaseGlobal.Client_id, ClaseGlobal.Client_secret, request )
                .enqueue( new RetrofitCallbackWrapperExperian<>(callback) );
    }

}
