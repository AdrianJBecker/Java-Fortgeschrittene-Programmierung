package org;

import java.util.ArrayList;
import java.util.List;

public class Post {
    
    private String text;
    private int likeCount;
    private String imagePath;
    private String publishId;
    private List<Comment> comments = new ArrayList<>();


    public Post(String text){
        TextValidator.validate(text);
        this.text = text;
        this.likeCount = 0;
    }

    
    public void increaseLikes(){
        likeCount ++;
    }
    
    public int getLikeCount(){
        return likeCount;
    }
    
    public void setText(String newText){
        TextValidator.validate(newText);
        this.text = newText;
    }
    
    public String getText(){
        return text;
    }



}
