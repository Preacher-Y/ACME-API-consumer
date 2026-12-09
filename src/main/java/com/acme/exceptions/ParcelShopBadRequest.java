package com.acme.exceptions;

public class ParcelShopBadRequest extends RuntimeException {
    public ParcelShopBadRequest(String message) {
        super(message);
    }
}
