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
import org.example.jamyaps.HibernateORM.entity.LikedSong;
import org.example.jamyaps.HibernateORM.entity.Review;
import org.example.jamyaps.JamYapsApplication;
import org.example.jamyaps.SpotifyAPI.models.modelObjects.Artist;
import org.example.jamyaps.SpotifyAPI.models.modelObjects.ArtistSimplified;
import org.example.jamyaps.SpotifyAPI.models.modelObjects.Show;
import org.example.jamyaps.controller.AddReviewController;
import org.example.jamyaps.controller.itemDB.ItemDB;

import java.io.IOException;
import java.net.URISyntaxException;
import java.text.DecimalFormat;
import java.util.List;

 public class ArtistItemPageSpotifyController extends ItemPageSpotify {

     //fields
    @FXML
    public Label artistName;
    public Label artistDescription;
    public Label songName;
    public Label followStatus;
    public Label followerCount;
    public Label tempReview;
    @FXML
    public GridPane reviewGrid;

     /**
      * formats the number of followrs an artist has and displays it
      * @param artist
      */
    private void displayFollowers(Artist artist)
    {
        DecimalFormat decimalFormat = new DecimalFormat("#,###.##");
        followerCount.setText(decimalFormat.format(artist.getFollowers().getTotal()));
        //followerCount.setText(String.valueOf(artist.getFollowers().getTotal()));
    }

     /**
      *  //used to display artist desricption
      * @param artist
      */
    private void displayArtistDescription(Artist artist)
    {
        //logic set The label to the the songDescription for whatever song is to be displayed here
        //might want to retrive a spefic song object perhaps? having a spefic song will make the process easier
        //since ill be able to consistently load the same data across pages
        artistDescription.setText(artist.getName());
    }


     /**
      *  //displays song name
      * @param artist
      */
    private void displayArtistName(Artist artist)
    {
        //logic set The label to the the song name for whatever song is to be displayed here
        artistName.setText(artist.getName());

    }

     /**
      * displays artists information
      * @throws IOException
      * @throws InterruptedException
      */
    @Override
    public void loadItem() throws IOException, InterruptedException, URISyntaxException {
        Artist artist;
        ArtistSimplified artistSimplified;
        if(this.item instanceof Artist) {
            artist = (Artist) this.item;
        }
        else
        {
             artistSimplified = (ArtistSimplified) this.item;
             artist = apiInterface.getArtist(artistSimplified.getId());
        }

        displayArtistName(artist);
        displayArtistDescription(artist);
        displayFollowers(artist);
        loadReviews();
    }

     /**
      * loads up all the reviews spefic to this artist. gets the list of reviews from reviewDAO
      * and displays them all
      * @throws IOException
      * @throws InterruptedException
      */
    @Override
    public void loadReviews()
    {
        Artist artist;
        ArtistSimplified artistSimplified;
        List<Review> reviewList;

        if(this.item instanceof Artist) {
            artist = (Artist) this.item;
            reviewList = reviewDAO.findAllByTargetId(artist.getId());
        }
        else
        {
            artistSimplified = (ArtistSimplified) this.item;
            reviewList = reviewDAO.findAllByTargetId(artistSimplified.getId());
        }

        int columns = 2; //2 columns per row
        int currCol = 0;
        int currRow = 0;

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


     /**
      *  load in the add review page. Passses string to the controller, indicating, what the review is for
      *  alongside the item to be reviewed
      */
    public void onAddReviewButtonClick() throws IOException, URISyntaxException, InterruptedException {
        Artist artist;//loads in view
        ArtistSimplified artistSimplified;//if the item is an artistSimplified

        if(this.item instanceof Artist)
        {
            artist = (Artist) this.item;
        }
        else
        {
            //cast item to be an artistSimplified object
            artistSimplified = (ArtistSimplified) this.item;
            //uses the id from, that object to get the regular artist object for that song, used
            //for the purposes of writing a review
            artist = apiInterface.getArtist(artistSimplified.getId());
        }
        FXMLLoader fxmlLoader = new FXMLLoader(JamYapsApplication.class.getResource("/org/example/jamyaps/review-creation-page.fxml"));

        //loads the scene of the view into a parent object
        Parent mainPage = fxmlLoader.load();

        //crates a controller object associated with the view
        AddReviewController controller = fxmlLoader.getController();


        controller.setModelObject("ARTIST",artist);
        controller.setUser(this.user);
        System.out.println(this.user);
        controller.setMainStage(mainStageStatic);


        //create new scene into the stage
        mainStageStatic.setScene(new Scene(mainPage));
        //display scene
        mainStageStatic.show();
    }


}

