package org;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class MainViewController {

    Post post = new Post();

    //Label 
    @FXML
    private Label likeAmountLabel;
    
    @FXML
    private Label timestampLabel;

    //Buttons
    @FXML
    private Button likeButton;

    @FXML 
    private Button editButton;

    @FXML
    private Button commentButton;

    @FXML
    private Button deleteButton;

    @FXML
    private void initialize(){
        likeAmountLabel.setText("0");
    }

    @FXML private void updateView(){
        likeAmountLabel.setText(String.valueOf(post.getLikes()));
    }

    @FXML
    private void handleLikeButton(ActionEvent event){
        post.increaseLikes();
        updateView();
    }  




}
