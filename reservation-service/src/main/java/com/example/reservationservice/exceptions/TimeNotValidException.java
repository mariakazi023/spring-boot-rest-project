package com.example.reservationservice.exceptions;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class TimeNotValidException extends RuntimeException {
    private String message;
}
