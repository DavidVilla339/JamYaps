/**
 * Author David Villa
 * takes in apiInterface and the id for spefic type of media, to initlize and display nessesary
 * data for pafge operations
 */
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
import org.example.jamyaps.SpotifyAPI.models.modelObjects.Album;
import org.example.jamyaps.SpotifyAPI.models.modelObjects.Artist;
import org.example.jamyaps.SpotifyAPI.models.modelObjects.ArtistSimplified;
import org.example.jamyaps.controller.AddReviewController;
import org.example.jamyaps.controller.itemDB.ItemDB;

import java.io.IOException;
import java.util.List;

public class AlbumItemPageSpotifyController extends ItemPageSpotify {

    @FXML
    public Label tempReview;
    public Label songList;
    public Label albumDescription;
    public Label albumName;

    //FXML element//Used to display all the items for its page's respective media
    @FXML
    private GridPane reviewGrid;


    /**
     * displays album information
     * @throws IOException
     * @throws InterruptedException
     */
    @Override
    public void loadItem() throws IOException, InterruptedException {
        Album album = (Album) this.item;
        albumName.setText(album.getName());
        String artistNames = "";
        for(ArtistSimplified element: album.getArtists())
        {
            artistNames+=element.getName() + " ";
        }
        albumDescription.setText("Release Date: "+album.getReleaseDate() +"\nArtists: "+artistNames);
        loadReviews();
    }

    /**
     *  load in the add review page. Passses string to the controller, indicating, what the review is for
     *  alongside the item to be reviewed
     */
    public void onAddReviewButtonClick() throws IOException {

        Album album = (Album) this.item;//loads in view
        FXMLLoader fxmlLoader = new FXMLLoader(JamYapsApplication.class.getResource("/org/example/jamyaps/review-creation-page.fxml"));

        //loads the scene of the view into a parent object
        Parent mainPage = fxmlLoader.load();

        //crates a controller object associated with the view
        AddReviewController controller = fxmlLoader.getController();


        controller.setModelObject("ALBUM",album);
        controller.setUser(this.user);
        System.out.println(this.user);
        controller.setMainStage(mainStageStatic);


        //create new scene into the stage
        mainStageStatic.setScene(new Scene(mainPage));
        //display scene
        mainStageStatic.show();
    }

    /**
     * loads up all the reviews spefic to this album. gets the list of reviews from reviewDAO
     * and displays them all
     * @throws IOException
     * @throws InterruptedException
     */
    @Override
    public void loadReviews() throws IOException, InterruptedException {
        Album album = (Album) this.item;


        int columns = 2; //2 columns per row
        int currCol = 0;
        int currRow = 0;

        List<Review> reviewList = reviewDAO.findAllByTargetId(album.getId());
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
