package org.exception;

public class EmptyTextException extends RuntimeException {
    public EmptyTextException(){
        super("Der Text darf nicht leer sein.");
    }
}
