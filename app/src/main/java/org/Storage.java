package org;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class Storage{

    public void savePost(Post post)  throws IOException{
        BufferedWriter writer = new BufferedWriter(new FileWriter("datei.txt"));
        writer.write(post.getText());
        System.out.println("erfolgreich gespeichert");
        writer.close();
    }

    public void loadPost(Post post) throws IOException{
        BufferedReader reader = new BufferedReader(new FileReader("datei.txt"));
        post.setText(reader.readLine());
        reader.close();
    }

    public void saveComment(Comment comment) {
    }

    /*public Comment loadComment() {
    }*/
    
}
