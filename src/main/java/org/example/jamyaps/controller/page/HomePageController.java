package org.example.jamyaps.controller.page;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import org.example.jamyaps.SpotifyAPI.SpotifyApi;
import org.example.jamyaps.SpotifyAPI.models.modelObjects.Track;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Arrays;

/**
 * @author David Villas
 * Controller for the Home Page, displaying songs in a grid
 */
public class HomePageController extends ItemsPage
{

    private final SpotifyApi apiInterface =  new SpotifyApi();
    private Label testMessage;
    Track[] list;

    @FXML
    private TextField searchBar;
    @FXML
    private GridPane homeGrid;

    /**
     * Initializes the HomePage. Loads some songs into the grid.
     * Note: Home Page currently will only load songs
     */
    @FXML
    private void initialize() throws IOException, InterruptedException, URISyntaxException {
        loadSongs();
    }

    /**
     * Loads song items into the home page grid.
     * Each song item is unique and displayed in its own cell
     */
    private void loadSongs() throws IOException, InterruptedException, URISyntaxException {
        int columns = 2; //2 columns per row
        int currCol = 0;
        int currRow = 0;

        list = apiInterface.getTrackRecommendations().getItems();

        try {
            for (int i = 0; i<6; i++) {
                Pane songItem = this.loadItem("/org/example/jamyaps/song-item.fxml", list[i].getId());
                homeGrid.add(songItem, currCol, currRow);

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
     * When the "See More" button is clicked.
     * Supposed to load different songs (placeholder logic for now)
     */
    public void onSeeMoreButton()
    {
        testMessage.setText("See more clicked");
    }


    public void onSearchButton() throws IOException, InterruptedException, URISyntaxException {

        String trackToSearch = searchBar.getText();
        if (!trackToSearch.isEmpty()) {

            int columns = 2; //2 columns per row
            int currCol = 0;
            int currRow = 0;
            homeGrid.getChildren().clear();

            list = apiInterface.trackSearch(trackToSearch).getItems();

            try {
                for (int i = 0; i < 6; i++) {
                    Pane songItem = this.loadItem("/org/example/jamyaps/song-item.fxml", list[i].getId());
                    homeGrid.add(songItem, currCol, currRow);

                    currCol++;
                    if (currCol >= columns) {
                        currCol = 0;
                        currRow++;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

        }
    }
}
