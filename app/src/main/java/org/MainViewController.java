package org;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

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
     private ListView<Comment> commentsListView;

    @FXML
    private void initialize(){
        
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
}


