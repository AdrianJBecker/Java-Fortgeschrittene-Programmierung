package org.example;

import java.time.LocalDateTime;
import java.util.UUID;

import org.example.exception.EmptyTextException;
import org.example.exception.TextTooLongException;

public class Comment {
    
    private final int maxTextLength = 280;
    private final String id;
    private final String text;
    private final LocalDateTime timestamp;
    

    public Comment(String text){
        this(UUID.randomUUID().toString(), text, LocalDateTime.now());
    }

    public Comment(String id, String text, LocalDateTime timestamp) {
        this.id = id;
        this.text = text;
        this.timestamp = timestamp;
    }

    private void validateText(String text){
        if(text == null || text.isBlank()){
            throw new EmptyTextException();
        }
        if(text.length() > maxTextLength){
            throw new TextTooLongException(text.length(), maxTextLength);
        }
    }

    public String getId(){
        return id;
    }

    public String getText(){
        return text;
    }

    public LocalDateTime getTimestamp(){
        return timestamp;
    }

}
