package org.example.jamyaps.controller.itemPageSpotify;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import org.example.jamyaps.HibernateORM.entity.Review;
import org.example.jamyaps.JamYapsApplication;
import org.example.jamyaps.SpotifyAPI.models.modelObjects.Show;
import org.example.jamyaps.SpotifyAPI.models.modelObjects.Track;
import org.example.jamyaps.controller.AddReviewController;
import org.example.jamyaps.controller.itemDB.ItemDB;

import java.io.IOException;
import java.util.List;

public class PodcastItemPageSpotifyController extends ItemPageSpotify {

    //for the most part the podcast, and albums will be similar to this song page

    //local fields
    public Label tempReview;
    public Label podcastPlayStatus;
    public Label podcastDescription;
    public Label podcastName;
    @FXML
    public GridPane reviewGrid;

    //used to display
    private void displayPodcastDescription(Show show) {
      //displays show description
        podcastDescription.setText(show.getDescription());
    }

    //displays song name
    private void displayPodcastName(Show show) {
        //logic set The label to the the song name for whatever song is to be displayed here
        podcastName.setText(show.getName());
    }

    /**
     * displays podcast information
     * @throws IOException
     * @throws InterruptedException
     */
    @Override
    public void loadItem() throws IOException, InterruptedException {
        Show show = (Show) this.item;
        displayPodcastName(show);
        displayPodcastDescription(show);
        loadReviews();
    }

    /**
     *  load in the add review page. Passses string to the controller, indicating, what the review is for
     *  alongside the item to be reviewed
     */
    public void onAddReviewButtonClick() throws IOException {

        Show show = (Show) this.item;//loads in view
        FXMLLoader fxmlLoader = new FXMLLoader(JamYapsApplication.class.getResource("/org/example/jamyaps/review-creation-page.fxml"));

        //loads the scene of the view into a parent object
        Parent mainPage = fxmlLoader.load();

        //crates a controller object associated with the view
        AddReviewController controller = fxmlLoader.getController();


        controller.setModelObject("SHOW",show);
        controller.setUser(this.user);
        System.out.println(this.user);
        controller.setMainStage(mainStageStatic);


        //create new scene into the stage
        mainStageStatic.setScene(new Scene(mainPage));
        //display scene
        mainStageStatic.show();
    }

    /**
     * Loads in all reviews for this perticular Podcast
     */
    @Override
    public void loadReviews() throws IOException, InterruptedException {
        Show show = (Show) this.item;


        int columns = 2; //2 columns per row
        int currCol = 0;
        int currRow = 0;

        List<Review> reviewList = reviewDAO.findAllByTargetId(show.getId());
        try {
            for (Review element: reviewList) {
                // Load the FXML for an individual song item
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/jamyaps/review-item.fxml"));
                Pane reviewItem = loader.load();

                // Get the controller for the song item
                ItemDB controller = loader.getController();
                controller.loadItem();

                controller.setMainStage(mainStageStatic);
                controller.setUser(user);
                controller.setId(element.getId());

                controller.loadItem();


                // Actually add the item to the grid
                reviewGrid.add(reviewItem, currCol, currRow);

                currCol++;
                if(currCol >= columns) {
                    currCol = 0;
                    currRow++;
                }
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
    }


}
