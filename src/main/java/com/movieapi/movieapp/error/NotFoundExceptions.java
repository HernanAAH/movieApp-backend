package com.movieapi.movieapp.error;

public class NotFoundExceptions extends RuntimeException{

    public NotFoundExceptions(String cadena){
        super(cadena);
    }
}
