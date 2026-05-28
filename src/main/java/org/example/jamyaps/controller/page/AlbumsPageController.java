package org.example.jamyaps.controller.page;

import javafx.fxml.FXML;
import javafx.scene.layout.GridPane;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import org.example.jamyaps.SpotifyAPI.models.modelObjects.Album;
import java.io.IOException;
import java.net.URISyntaxException;


public class AlbumsPageController extends ItemsPage {

    private Label testMessage;
    Album[] list;

    @FXML
    private GridPane albumGrid;

    /**
     * Initializes the HomePage. Loads some songs into the grid.
     * Note: Home Page currently will only load songs
     */
    @FXML
    private void initialize() throws IOException, InterruptedException, URISyntaxException {
        loadAlbums();
    }

    /**
     * Loads song items into the home page grid.
     * Each song item is unique and displayed in its own cell
     */
    private void loadAlbums() throws IOException, InterruptedException, URISyntaxException {
        int columns = 2; //2 columns per row
        int currCol = 0;
        int currRow = 0;

        list = apiInterface.getAlbumRecommendations().getItems();

        try {
            for (int i = 0; i<9; i++) {
                Pane albumItem = this.loadItem("/org/example/jamyaps/album-item.fxml", list[i].getId());
                albumGrid.add(albumItem, currCol, currRow);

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
