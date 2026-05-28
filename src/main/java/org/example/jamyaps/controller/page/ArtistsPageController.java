 /**
 * Pange cxontroller for the main aristst page. this page basically displays a bunch of artists items
 */
package org.example.jamyaps.controller.page;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import org.example.jamyaps.SpotifyAPI.models.modelObjects.Artist;

import java.io.IOException;
import java.net.URISyntaxException;

 public class ArtistsPageController extends ItemsPage {

    private Label testMessage;
    private Artist[] list;

    @FXML
    private GridPane artistGrid;

    /**
     * Initializes the HomePage. Loads some songs into the grid.
     * Note: Home Page currently will only load songs
     */
    @FXML
    private void initialize() throws IOException, InterruptedException, URISyntaxException {
        loadArtists();
    }

    /**
     * Loads song items into the home page grid.
     * Each song item is unique and displayed in its own cell
     */
    private void loadArtists() throws IOException, InterruptedException, URISyntaxException {
        int columns = 2; //2 columns per row
        int currCol = 0;
        int currRow = 0;

        //gets an array of artist objects
        list = apiInterface.getArtistRecommendations().getItems();

        try {
            for (int i = 0; i<6; i++) {
                Pane artistsItem = this.loadItem("/org/example/jamyaps/artist-item.fxml", list[i].getId());
                artistGrid.add(artistsItem, currCol, currRow);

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

