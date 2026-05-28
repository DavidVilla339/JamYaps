package org.example.jamyaps.controller.itemDB;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.example.jamyaps.HibernateORM.dao.ReviewDAO;
import org.example.jamyaps.HibernateORM.entity.Review;

import java.io.IOException;

public class ReviewItemController extends ItemDB
{
    @FXML
    public Label userScore;
    @FXML
    private Label userReview;
    @FXML
    private Label userName;

    private Label songPlayStatus;
    private ReviewDAO reviewDAO = new ReviewDAO();


    // methods

    //methods

    //the idea is a page that loads a page that displays different songs/podcast/albums, it must call the set
    //objects for this class first, pass in the object nesesary, when they are passed in as arguments for
    //this function, the display functions will set display the necessary info


    //displays username of the user onto the loaded item
    private void displayUserName()
    {
        Review review = reviewDAO.findOneById(reviewId);
        if (review == null) {
            userName.setText("Unknown User");
            return;
        }

        if (review.getUser() == null) {
            userName.setText("Anonymous");
            return;
        }

        userName.setText(review.getUser().getUserName());
    }
    //displays useReview of the user onto the loaded item for the related media/artist
    private void displayUserReviewOrBio() {
        //displays review
        Review review = reviewDAO.findOneById(reviewId);
        if (review == null) {
            userReview.setText(" .... ");
            return;
        }

        userReview.setText(review.getReview());
    }
    private void displayRating()
    {
        Review review = reviewDAO.findOneById(reviewId);
        if (review == null) {
            userScore.setText("Null");
            return;
        }

        userScore.setText(String.valueOf(review.getRating()));
    }

    @Override
    public void loadItem() throws IOException, InterruptedException {
        displayUserName();
        displayUserReviewOrBio();
        displayRating();
    }

    public void onItemButton() throws IOException, InterruptedException {
        this.changePage("/org/example/jamyaps/user-page.fxml",  user);
    }



}
