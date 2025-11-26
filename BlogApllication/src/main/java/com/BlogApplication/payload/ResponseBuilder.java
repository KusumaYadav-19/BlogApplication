package com.BlogApplication.payload;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class ResponseBuilder {

    public static <T> ResponseEntity<ApiResponse<T>> success(T data, String message) {
        return ResponseEntity.ok(new ApiResponse<>(true, message, data));
    }

    public static ResponseEntity<ApiResponse<Object>> error(String message, HttpStatus status) {
        return new ResponseEntity<>(new ApiResponse<>(false, message, null), status);
    }
}
