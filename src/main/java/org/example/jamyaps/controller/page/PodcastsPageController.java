/**
 * Author David Villa
 * main page for podcasts, will display a bunch of podcast to select
 */
package org.example.jamyaps.controller.page;

import javafx.fxml.FXML;
import javafx.scene.layout.GridPane;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import org.example.jamyaps.SpotifyAPI.models.modelObjects.Show;
import java.io.IOException;
import java.net.URISyntaxException;


public class PodcastsPageController extends ItemsPage {

    private Label testMessage;
    private Show[] list;

    @FXML
    public GridPane podcastGrid;


    /**
     * Initializes the HomePage. Loads some songs into the grid.
     * Note: Home Page currently will only load songs
     */
    @FXML
    private void initialize() throws IOException, InterruptedException, URISyntaxException {
        loadPodcasts();
    }

    /**
     * Loads song items into the home page grid.
     * Each song item is unique and displayed in its own cell
     */
    private void loadPodcasts() throws IOException, InterruptedException, URISyntaxException {
        int columns = 2; //2 columns per row
        int currCol = 0;
        int currRow = 0;

      //get a list of random shows from api
        list = apiInterface.getShowRecommendations().getItems();

        try {
            for (int i = 0; i<6; i++) {
                Pane showItem = this.loadItem("/org/example/jamyaps/podcast-item.fxml", list[i].getId());
                podcastGrid.add(showItem, currCol, currRow);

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

    public void onSeeMoreButton() {
        testMessage.setText("See more clicked");
    }


}
