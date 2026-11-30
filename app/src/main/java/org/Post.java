package org;

public class Post {
    int likes;
    public Post(){
        likes = 0;
    }

    public void increaseLikes(){
        likes++;
    }

    public int getLikes(){
        return likes;
    }
}
