package com.example.nsilva.miapp1.service;

import com.example.nsilva.miapp1.model.response.ResponseExperian;

public interface APICallbackE<T> {
        void onSuccess(T response);
        void onFailure(int errorCode, String errorMessage, ResponseExperian errorResponse );
}
