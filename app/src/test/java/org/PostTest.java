package org;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.exception.EmptyTextException;
import org.exception.TextTooLongException;

public class PostTest {

    //prüft, ob ein neuer Post mit 0 Likes startet.
    @Test
    void newPostStartsWithZeroLikes() {
        Post post = new Post("Hallo");

        assertEquals(0, post.getLikeCount());
    }
    
    // Prüft, ob ein Like den Zähler um eins erhöht.
    @Test
    void addLikeIncreasesCountByOne() {
        Post post = new Post("Hallo");

        post.increaseLikes();
        assertEquals(1, post.getLikeCount());
    }

    // Prüft, ob der neue Text gespeichert wird und die Likes erhalten bleiben.
    @Test
    void editingTextPreservesLikes() {
        Post post = new Post("Alter Text");
        post.increaseLikes();

        post.setText("Neuer Text");
        assertEquals("Neuer Text", post.getText());
        assertEquals(1, post.getLikeCount());

    }

    // Prüft, ob ein Text mit genau 280 Zeichen gespeichert wird.
    @Test
    void acceptsExactly280Characters() {
        String text = "a".repeat(280);

        Post post = new Post(text);

        assertEquals(text, post.getText());
    }

    // Prüft, ob ein Text mit 281 Zeichen abgelehnt wird.
    @Test
    void rejectsTextWith281charcters() {
        String text = "a".repeat(281);

        assertThrows(TextTooLongException.class, () -> new Post(text));
    }

    // Prüft, ob ein leerer Text abgelehnt wird.
    @Test
    void rejectsEmptyText(){
        String text ="";
        assertThrows(EmptyTextException.class, () -> new Post (text));
    }

    // Prüft, ob Text aus reinen Leerzeichen abgelehnt wird.
    @Test
    void rejectsWhitespaceOnlyText() {
        String text = "  ";

        assertThrows(EmptyTextException.class, () -> new Post(text));
        
    }

    // Prüft, ob ein fehlender Text (null) abgelehnt wird.
    @Test
    void rejectsNullText(){
        String text =  null;

        assertThrows(EmptyTextException.class, () -> new Post(text));
    }

    // Prüft, ob der alte Text nach einer ungültigen Änderung erhalten bleibt.
    @Test
    void InvalidEditPreservesPreviousText() {
        Post post = new Post("Alter Text");

        assertThrows(EmptyTextException.class, () -> post.setText(""));

        assertEquals("Alter Text", post.getText());
    }

}


