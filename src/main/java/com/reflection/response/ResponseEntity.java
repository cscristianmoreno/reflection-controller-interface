package com.reflection.response;

import com.reflection.utils.JSONUtil;

import jakarta.servlet.http.HttpServletResponse;

public class ResponseEntity<T> {
    private Integer status;
    private T value;

    public ResponseEntity(final Integer status, final T value) {
        this.status = status;
        this.value = value;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    @Override
    public String toString() {
        try {
            return JSONUtil.objectToString(this);
        } catch (Exception e) {
            return "Json has been failed :(";
        }
    }
}
