package com.reflection.utils;

public enum HttpMethod {
    GET("GET"),
    POST("POST"),
    PUT("PUT"),
    DELETE("DELETE"),
    PATCH("PATCH");

    private final String method;

    HttpMethod(final String method) {
        this.method = method;
    }

    public String getMethod() {
        return method;
    }
}
