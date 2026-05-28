/**
 * Author David Villa
 * takes in apiInterface and the id for spefic type of media, to initlize and display nessesary
 * data for page operations
 */
package org.example.jamyaps.controller.itemPageSpotify;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import org.example.jamyaps.HibernateORM.dao.LikedSongDAO;
import org.example.jamyaps.HibernateORM.entity.LikedSong;
import org.example.jamyaps.HibernateORM.entity.Review;
import org.example.jamyaps.HibernateORM.entity.User;
import org.example.jamyaps.JamYapsApplication;
import org.example.jamyaps.SpotifyAPI.enums.ModelObjectTypes;
import org.example.jamyaps.SpotifyAPI.models.modelObjects.Artist;
import org.example.jamyaps.SpotifyAPI.models.modelObjects.ArtistSimplified;
import org.example.jamyaps.SpotifyAPI.models.modelObjects.Track;
import org.example.jamyaps.controller.AddReviewController;
import org.example.jamyaps.controller.itemDB.ItemDB;
import org.example.jamyaps.controller.itemDB.UserItemController;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.List;


public class TrackItemPageSpotifyController extends ItemPageSpotify {


    //fields
    @FXML
    public Label tempReview;
    public Label songPlayStatus;
    public Label songDescription;
    public Label songName;
    public Label likeStatus;


    //FXML element//Used to display all the items for its page's respective media
    @FXML
    private GridPane reviewGrid;


    /**
     * /used to display song discrpiton
     * @param track
     */
    private void displaySongDescription(Track track)
    {
      //displays track info as a string
        String artistNames = "";
        for(ArtistSimplified element: track.getArtists())
        {
            artistNames+=element.getName() + " ";
        }
        songDescription.setText("Artists: "+ artistNames);
    }

    /**
     *  //displays song name
     * @param track
     */
    private void displaySongName(Track track)
    {
        //logic set The label to the the song name for whatever song is to be displayed here
        songName.setText(track.getName());
    }

    /**
     * displays track information
     * @throws IOException
     * @throws InterruptedException
     */
    @Override
    public void loadItem() throws IOException, InterruptedException {
        Track track = (Track) this.item;
        displaySongName(track);
        displaySongDescription(track);
        loadReviews();
    }

    /**
     *  load in the add review page. Passses string to the controller, indicating, what the review is for
     *  alongside the item to be reviewed
     */
    public void onAddReviewButtonClick() throws IOException {
        Track track = (Track) this.item;//loads in view
     FXMLLoader fxmlLoader = new FXMLLoader(JamYapsApplication.class.getResource("/org/example/jamyaps/review-creation-page.fxml"));

       //loads the scene of the view into a parent object
      Parent mainPage = fxmlLoader.load();

       //crates a controller object associated with the view
      AddReviewController controller = fxmlLoader.getController();

      //sets the controller with the needed objects to perform page operations
    //controller.setObjects(mainStage,currentUser);
      //controller.setTrack(currentTrack);

        controller.setModelObject("TRACK",track);
        controller.setUser(this.user);
        System.out.println(this.user);
        controller.setMainStage(mainStageStatic);



     //sets the type of review we are writing, not sure how this will actually work honestly
       //we will have to associate songs with reviews for those songs
     //  controller.typeOfReview("SONG");

      //create new scene into the stage
        mainStageStatic.setScene(new Scene(mainPage));
       //display scene
        mainStageStatic.show();
    }


    /**
     * Loads in all reviews for this perticular track
     */
    @Override
    public void loadReviews() throws IOException, InterruptedException {
        Track track = (Track) this.item;


        int columns = 2; //2 columns per row
      int currCol = 0;
      int currRow = 0;

     List<Review> reviewList = reviewDAO.findAllByTargetId(track.getId());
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
     * method to add song to the mlist of LikedSongs
     */
    public void onLikeButton() {
        Track track = (Track)this.item;
        LikedSong likedSong = new LikedSong();
        LikedSongDAO likedSongDAO = new LikedSongDAO();
        //set the user for liked song
        likedSong.setUser(this.user);
        //track id gets set in LikedSong object
       likedSong.setSongId(track.getId());

       likedSongDAO.create(likedSong);

        likeStatus.setText("Added to Likes");

    }

    /**
     * method to play this perticular track
     * @throws IOException
     * @throws URISyntaxException
     * @throws InterruptedException
     */
    public void onPlayItemButton() throws IOException, URISyntaxException, InterruptedException {
        Track track = (Track) this.item;
        this.apiInterface.playTrack(track.getId());

    }

}
