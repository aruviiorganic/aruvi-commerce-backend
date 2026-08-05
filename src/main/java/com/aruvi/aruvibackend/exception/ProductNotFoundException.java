package com.aruvi.aruvibackend.exception;

public class ProductNotFoundException
        extends ApiException {

    public ProductNotFoundException(
            Long id
    ) {

        super("Product not found : " + id);

    }

}