package org;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

import org.exception.EmptyTextException;
import org.exception.TextTooLongException;

public class Comment {
    
    private int maxTextLength = 280;
    private String id;
    private String text;
    private LocalDateTime timestamp;
    

    public Comment(String text){
        this(UUID.randomUUID().toString(), text, LocalDateTime.now());
    }

    public Comment(String id, String text, LocalDateTime timestamp) {
        this.id = id;
        this.text = text;
        this.timestamp = timestamp;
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

    public void changeText(String newText){
        text = newText;
    }

    // Damit der Listen Eintrag richtig formatiert ist
    @Override
    public String toString() {
        String time = timestamp.format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        return time + " " + getText();
    }


}
