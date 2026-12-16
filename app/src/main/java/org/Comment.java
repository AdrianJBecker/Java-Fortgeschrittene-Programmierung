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


    // Damit der Listen Eintrag richtig formatiert ist
    @Override
    public String toString() {
        String time = timestamp.format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        return time + " " + getText();
    }


}
