 /**
 * MainPage for all Tracks
 */
package org.example.jamyaps.controller.page;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import org.example.jamyaps.SpotifyAPI.models.modelObjects.Track;

import java.io.IOException;
import java.net.URISyntaxException;

 public class TracksPageController extends ItemsPage {

    private Label testMessage;
    Track[] list;

    @FXML
    private GridPane songGrid;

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

        // Example: normally you would get IDs dynamically from your API
        list = this.apiInterface.getTrackRecommendations().getItems();

        try {
            for (int i = 0; i<6; i++) {
                Pane songItem = this.loadItem("/org/example/jamyaps/song-item.fxml", list[i].getId());
                songGrid.add(songItem, currCol, currRow);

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

    //when the see more button is clicked . supposed to load different songs
    public void onSeeMoreButton()
    {
        testMessage.setText("See more clicked");
    }
}
