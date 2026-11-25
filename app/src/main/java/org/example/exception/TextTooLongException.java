package org.example.exception;

public class TextTooLongException extends RuntimeException {
    
    public TextTooLongException(int actualLength, int maxLength){
        super("Der Text ist zu lang: " + actualLength + " Zeichen (maximal " + maxLength + " erlaubt).");
    }
}
