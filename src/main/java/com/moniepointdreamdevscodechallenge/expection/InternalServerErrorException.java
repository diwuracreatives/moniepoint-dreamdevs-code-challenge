package com.moniepointdreamdevscodechallenge.expection;

public class InternalServerErrorException extends RuntimeException {
    public InternalServerErrorException(String message) {
        super(message);
    }
}
