package com.example.nsilva.miapp1.service;

import com.example.nsilva.miapp1.outNegocio;

public interface APICallback<T> {
    void onSuccess(T response);
    void onFailure(int errorCode, String errorMessage, outNegocio errorResponse );
}
