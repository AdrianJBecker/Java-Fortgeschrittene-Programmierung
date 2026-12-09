package org;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextInputDialog;

public class MainViewController {

    private Post post;

    @FXML
    private Label likeAmountLabel;

    @FXML
    private TextField newPostField;

    @FXML
    private Label postTextLabel;

    @FXML
    private Label statusLabel;

    @FXML
    private Label timestampLabel;

    @FXML
    private Button likeButton;

    @FXML
    private Button createButton;

    @FXML
    private Button editButton;

    @FXML
    private Button commentButton;

    @FXML
    private Button deleteButton;

    @FXML
    private void initialize() {
        updateView();
    }

    // // Erstellt und zeigt einen Post an.
    @FXML
    private void handleCreateButton() {
        if (post != null) {
            return;
        }

        try {
            post = new Post(newPostField.getText());
            newPostField.clear();
            statusLabel.setText("");
            updateView();
        } catch (IllegalArgumentException exception) {
            statusLabel.setText(exception.getMessage());
        }
    }

    // Erhöht den Like-Zähler um eins und aktualisiert die Anzeige.
    @FXML
    private void handleLikeButton() {
        if (post != null) {
            post.addLike();
            updateView();
        }
    }

    //löscht den post nach dem man bestätigt hat.
    @FXML
private void handleDeleteButton() {
    if (post == null) {
        return;
    }

    Alert dialog = new Alert(
            Alert.AlertType.CONFIRMATION,
            "Möchtest du den aktuellen Post löschen?",
            ButtonType.OK,
            ButtonType.CANCEL
    );
    dialog.setHeaderText("Post löschen");

    if (dialog.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
        post = null;
        statusLabel.setText("");
        updateView();
    }
}

    // Öffnet einen Dialog zum Bearbeiten des Posttexts.
@FXML
private void handleEditButton() {
    if (post == null) {
        return;
    }

    TextInputDialog dialog = new TextInputDialog(post.getText());
    dialog.setTitle("Post bearbeiten");
    dialog.setHeaderText("Ändere den Text deines Posts");

    dialog.showAndWait().ifPresent(newText -> {
        try {
            post.setText(newText);
            statusLabel.setText("");
            updateView();
        } catch (IllegalArgumentException exception) {
            statusLabel.setText(exception.getMessage());
        }
    });
}

    // Aktualisiert den Posttext, die Likes und die Buttons.
    private void updateView() {
        boolean hasPost = post != null;

        postTextLabel.setText(hasPost ? post.getText() : "Noch kein Post");
        likeAmountLabel.setText("Likes: " + (hasPost ? post.getLikeCount() : 0));
        likeButton.setDisable(!hasPost);
        deleteButton.setDisable(!hasPost);
        editButton.setDisable(!hasPost);
        createButton.setDisable(hasPost);
        newPostField.setDisable(hasPost);
    }
}