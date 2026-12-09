package org;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.exception.EmptyTextException;
import org.exception.TextTooLongException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextInputDialog;

public class MainViewController {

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
    private TextField commentField;

    //Buttons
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
    private Button publishButton;

    @FXML
     private ListView<Comment> commentsListView;

     private Post post;

    @FXML
    private void initialize(){
        statusLabel.setText("");
        updateView();
    }

   @FXML 
   private void handleAddComment(){
          // Bearbeitungsmodus
          if(commentButton.getText().equals("Speichern")){
               // Kommentar aus Selected auswählen und als Instanz "comment" zugreifbar machen
               Comment comment = commentsListView.getSelectionModel().getSelectedItem();

               // Kommentar Änderungs Logik
               comment.changeText(commentField.getText());
               int index = commentsListView.getSelectionModel().getSelectedIndex();
               commentsListView.getItems().set(index, comment);

               // Zurücksetzen
               commentButton.setText("Kommentieren");
               commentField.clear();

          }

          // Kommentarmodus
          else{
               Comment comment = new Comment("ABC", commentField.getText(), LocalDateTime.now());
               commentsListView.getItems().add(comment);
               commentField.clear();
          }
          
   }

   @FXML
   private void handleCommentEdit(){
          // Bearbeitungsmodus
          commentButton.setText("Speichern");

          Comment comment = commentsListView.getSelectionModel().getSelectedItem();
          if (comment != null) {
               commentField.setText(comment.getText());
          }          
   }

   @FXML
   private void handleDelete(){
          Comment comment = commentsListView.getSelectionModel().getSelectedItem();

          // Kommentar Änderungs Logi
          int index = commentsListView.getSelectionModel().getSelectedIndex();
          commentsListView.getItems().remove(index);

          // Zurücksetzen
          commentButton.setText("Kommentieren");
          commentField.clear();
   }


   @FXML
    public void handleCreatePost() {
        try {
            post = new Post(newPostField.getText());
            newPostField.clear();
            statusLabel.setText("");
            updateView();
        } catch (EmptyTextException e) {
            statusLabel.setText(e.getMessage());
        } catch (TextTooLongException e) {
            statusLabel.setText(e.getMessage());
        }
    }

    @FXML
    public void handleLike() {
        if (post == null) {
            statusLabel.setText("Es existiert kein Post.");
            return;
        }
        post.increaseLikes();
        statusLabel.setText("");
        updateView();
    }

    
    private void updateView() {
        if (post == null) {
            postTextLabel.setText("Noch kein Post — bitte einen erstellen");
            likeAmountLabel.setText("Likes: 0");

            newPostField.setDisable(false);
            createButton.setDisable(false);

            likeButton.setDisable(true);
            editButton.setDisable(true);
            publishButton.setDisable(true);
            deleteButton.setDisable(true);
        } else {
            postTextLabel.setText(post.getText());
            likeAmountLabel.setText("Likes: " + post.getLikeCount());

            newPostField.setDisable(true);
            createButton.setDisable(true);

            likeButton.setDisable(false);
            editButton.setDisable(false);
            publishButton.setDisable(false);
            deleteButton.setDisable(false);
        }
    }
}


