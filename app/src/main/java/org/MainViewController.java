package org;

import java.io.IOException;
import java.time.LocalDateTime;
import org.exception.EmptyTextException;
import org.exception.TextTooLongException;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

public class MainViewController {

    // Label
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
    private Button saveButton;

    @FXML
    private Button deleteCommentButton;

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

    // Listen
    @FXML
     private ListView<Comment> commentsListView;

     private Post post;

    // Start
    @FXML
    private void initialize(){
        statusLabel.setText("");
        updateView();
    }

    // Update View
    private void updateView() {
        if (post == null) {
            // Kommentare deaktivieren
            commentField.setDisable(true);
            commentButton.setDisable(true);
            deleteCommentButton.setDisable(true);

            // Hinweis geben dass kein Post vorhanden ist!
            postTextLabel.setText("Noch kein Post — bitte einen erstellen");
            likeAmountLabel.setText("Likes: 0");

            newPostField.setDisable(false);
            createButton.setDisable(false);

            likeButton.setDisable(true);
            editButton.setDisable(true);
            publishButton.setDisable(true);
            deleteButton.setDisable(true);
        } else {
            // Kommmentarbereich akitvieren
            commentField.setDisable(false);
            commentButton.setDisable(false);
            deleteCommentButton.setDisable(false);

            // Likes aktivieren wenn Post vorhanden ist
            postTextLabel.setText(post.getText());
            likeAmountLabel.setText("Likes: " + post.getLikeCount());

            
            newPostField.setDisable(true);
            createButton.setDisable(true);

            likeButton.setDisable(false);
            editButton.setDisable(false);
            publishButton.setDisable(false);
            deleteButton.setDisable(false);
        }
        commentsListView.refresh();
    }

    // ##### Kommentare ##### 
    @FXML 
    private void handleAddComment(){
            // Bearbeitungsmodus
            if(commentButton.getText().equals("Speichern")){
                // Kommentar aus Selected auswählen und als Instanz "comment" zugreifbar machen
                    Comment comment = commentsListView.getSelectionModel().getSelectedItem();
                    comment.setText(commentField.getText());
                    updateView();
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
            Comment comment = commentsListView.getSelectionModel().getSelectedItem();
            if (comment != null) {
                commentField.setText(comment.getText());
                commentButton.setText("Speichern");
            }          
    }

    @FXML
    private void handleDeleteComment(){
        Comment comment = commentsListView.getSelectionModel().getSelectedItem();

            if (comment != null) {
                // Kommentar Änderungs Logi
                int index = commentsListView.getSelectionModel().getSelectedIndex();
                commentsListView.getItems().remove(index);

                // Zurücksetzen
                commentButton.setText("Kommentieren");
                commentField.clear();
            }
    }


    // ##### Post #####
    @FXML
    private void handlePostEdit(){
            if(editButton.getText().equals("Bearbeiten")){
                newPostField.setDisable(false);
                newPostField.setText(post.getText());
                editButton.setText("Speichern");
                editButton.setStyle("-fx-background-color: lightgreen;");
            }
            else{
                post.setText(newPostField.getText());
                editButton.setText("Bearbeiten");
                editButton.setStyle("");
                newPostField.clear();
                updateView();
            }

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
    public void handleDeletePost(){
        if(post != null){
            post = null;
        }
        commentsListView.getItems().clear();
        updateView();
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


    // ##### Speichern #####
    @FXML
    public void handleSavePost(){
        try{
            Storage storage = new Storage();
            storage.savePost(post);
        }
        catch(IOException e){
            System.out.println("Problem beim Speichern!");
        }
    }

    @FXML
    public void handleLoadPost(){
        Storage storage = new Storage();

        // falls kein Post erstellt wurde erstelle deinen dummy post der überschrieben wird
        if(post == null){
            try{post = new Post("Temporary Post");}
            catch(Exception e){
                System.out.println("Probleme beim Laden!");
            }
        }   
        try{
            storage.loadPost(post);
            System.out.println("erfolgreich geladen!");
            updateView();
        }
        catch(IOException e){
            System.out.println("Laden Fehlgeschlagen!");
        }
    }
}


