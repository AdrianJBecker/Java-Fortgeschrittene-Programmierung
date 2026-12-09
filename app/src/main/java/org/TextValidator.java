package org;

import org.exception.EmptyTextException;
import org.exception.TextTooLongException;

public class TextValidator {
    public static final int MAX_LENGTH = 280;

    private TextValidator() {
    }

    public static void validate(String text) {
        if (text == null || text.isBlank()) {
            throw new EmptyTextException();
        }
        if (text.length() > MAX_LENGTH) {
            throw new TextTooLongException(text.length(), MAX_LENGTH);
        }
    }
}
