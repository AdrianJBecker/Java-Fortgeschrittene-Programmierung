package org;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;


public class Comment {
    
    private String id;
    private String text;
    private LocalDateTime timestamp;
    

    public Comment(String text){
        this(UUID.randomUUID().toString(), text, LocalDateTime.now());
        TextValidator.validate(text);
    }

    public void setText(String text) {
        TextValidator.validate(text);
        this.text = text;
    }

    public Comment(String id, String text, LocalDateTime timestamp) {
        this.id = id;
        this.text = text;
        this.timestamp = timestamp;
        TextValidator.validate(text);
        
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


    // Objekt zu String konvertieren in der Kommentarliste
    @Override
    public String toString() {
        String time = timestamp.format(DateTimeFormatter.ofPattern("yyyy-MM-dd' | T: 'HH:mm:ss"));
        return time + " " + getText();
    }
}
