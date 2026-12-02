package org;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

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

    @FXML
    private void handleLikeButton() {
        if (post != null) {
            post.addLike();
            updateView();
        }
    }

    private void updateView() {
        boolean hasPost = post != null;

        postTextLabel.setText(hasPost ? post.getText() : "Noch kein Post");
        likeAmountLabel.setText("Likes: " + (hasPost ? post.getLikeCount() : 0));
        likeButton.setDisable(!hasPost);
        createButton.setDisable(hasPost);
        newPostField.setDisable(hasPost);
    }
}