package org.example.jamyaps.controller.itemDB;

import javafx.fxml.FXML;
import org.example.jamyaps.HibernateORM.entity.Review;
import javafx.scene.control.Label;
import java.io.IOException;

public class UserItemController extends ItemDB
{
    private Review currentReview;

    @FXML
    private Label userReview;
    @FXML
    private Label userName;
    private Label songPlayStatus;


    // methods

    //methods

    //the idea is a page that loads a page that displays different songs/podcast/albums, it must call the set
    //objects for this class first, pass in the object nesesary, when they are passed in as arguments for
    //this function, the display functions will set display the necessary info


    //displays username of the user onto the loaded item
    private void displayUserName() {
        userName.setText("Other user.temp");
    }
    //displays useReview of the user onto the loaded item for the related media/artist
    private void displayUserReviewOrBio() {
        userReview.setText(currentReview.toString());
    }

    @Override
    public void loadItem() throws IOException, InterruptedException {
        displayUserName();
        displayUserReviewOrBio();
    }

    public void onItemButton() throws IOException, InterruptedException {
        this.changePage("useritempage-view",  currentReview);
    }


}
