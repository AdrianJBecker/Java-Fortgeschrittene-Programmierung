package org;

public class Post {

    private String text;
    private int likeCount = 0;

    // Prüft und speichert den Posttext.
    public Post(String text) {
    setText(text);
}

    // Prüft und speichert den Posttext.
public void setText(String text) {
    if (text == null || text.isBlank()) {
        throw new IllegalArgumentException("Bitte gib einen Posttext ein.");
    }
    if (text.length() > 280) {
        throw new IllegalArgumentException("Der Post darf höchstens 280 Zeichen haben.");
    }
    this.text = text;
}

    // Gibt den aktuellen Posttext zurück.
    public String getText() {
        return text;
    }

    // Erhöht den Like-Zähler um eins.
    public void addLike() {
        likeCount++;
    }

    // Gibt die aktuelle Anzahl der Likes zurück.
    public int getLikeCount() {
        return likeCount;
    }
}