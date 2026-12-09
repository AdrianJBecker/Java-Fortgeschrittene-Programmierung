package org;

public class Post {

    private String text;
    private int likeCount = 0;

    public Post(String text) {
    setText(text);
}

public void setText(String text) {
    if (text == null || text.isBlank()) {
        throw new IllegalArgumentException("Bitte gib einen Posttext ein.");
    }
    if (text.length() > 280) {
        throw new IllegalArgumentException("Der Post darf höchstens 280 Zeichen haben.");
    }
    this.text = text;
}
    public String getText() {
        return text;
    }

    public void addLike() {
        likeCount++;
    }

    public int getLikeCount() {
        return likeCount;
    }
}