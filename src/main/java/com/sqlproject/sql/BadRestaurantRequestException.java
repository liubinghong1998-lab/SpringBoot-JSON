package com.sqlproject.sql;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class BadRestaurantRequestException extends RuntimeException {

    public BadRestaurantRequestException(String message) {
        super(message);
    }
}
