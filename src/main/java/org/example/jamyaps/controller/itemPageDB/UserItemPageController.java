package org.example.jamyaps.controller.itemPageDB;


import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import org.example.jamyaps.HibernateORM.dao.LikedSongDAO;
import org.example.jamyaps.HibernateORM.entity.LikedSong;
import org.example.jamyaps.HibernateORM.entity.Review;
import org.example.jamyaps.SpotifyAPI.models.modelObjects.Track;
import org.example.jamyaps.controller.itemDB.ItemDB;
import org.example.jamyaps.controller.itemSpotify.ItemSpotify;

import java.io.IOException;
import java.util.List;

public class UserItemPageController extends ItemPageDB
{
    //fields
    public Label username;
    public Label likeNumber;
    public Label followerNumber;
    public GridPane likedSongsGrid;
    private Label tempReview;
    private Label pageStatus;
    private Label userBio;

    private Button typeOfButton;


    /**
     * allows the function loadItem to be called upon the screen being displayed.
     * @throws IOException
     * @throws InterruptedException
     */
    @FXML
    public void initialize() throws IOException, InterruptedException {
        loadItem();
    }


    /**
     * sets the username label, to display the current user's username
     */
    private void displayUserName()
    {
        //logic set The label to the the song name for whatever song is to be displayed here
        username.setText(user.getUserName());
    }



    /**
     * method to load the items into the user page. also sets the username text, to display user's username
     * @throws IOException
     * @throws InterruptedException
     */
    @Override
    public void loadItem() throws IOException, InterruptedException {
        displayUserName();
        loadSongs();
    }


    /**
     * Loads song items into the profile grid.
     * Each song item is unique and displayed in its own cell
     */

    public void loadSongs() throws IOException, InterruptedException {

        LikedSongDAO likedSongDAO = new LikedSongDAO();

        int columns = 2; //2 columns per row
        int currCol = 0;
        int currRow = 0;

        List<LikedSong> likedSongList = likedSongDAO.findAllByTargetId(user.getId());

        System.out.println(likedSongList);
        try {
            for (LikedSong element: likedSongList) {
                // Load the FXML for an individual song item
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/jamyaps/song-item.fxml"));
                Pane songItem = loader.load();

                // Get the controller for the song item
                ItemSpotify controller = loader.getController();

                controller.setMainStage(mainStageStatic);
                controller.setUser(user);
                controller.setMediaId(element.getSongId());

                controller.loadItem();


                // Actually add the item to the grid
                likedSongsGrid.add(songItem, currCol, currRow);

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
