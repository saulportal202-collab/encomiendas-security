package com.encomiendas.app.excepciones;

public class ClienteNotFoundException extends Exception{

    public ClienteNotFoundException(String message) {
        super(message);
    }
}