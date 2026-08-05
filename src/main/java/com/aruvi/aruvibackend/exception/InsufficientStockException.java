package com.aruvi.aruvibackend.exception;

public class InsufficientStockException
        extends ApiException {

    public InsufficientStockException(
            String product
    ) {

        super(
                "Insufficient stock for " + product
        );

    }

}