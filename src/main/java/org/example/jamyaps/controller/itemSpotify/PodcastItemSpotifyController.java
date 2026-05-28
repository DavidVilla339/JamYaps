/**
 * @author David Villas
 * Controller for an indivdual Podcast item, displayed on various pages
 */
package org.example.jamyaps.controller.itemSpotify;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.example.jamyaps.SpotifyAPI.models.modelObjects.Show;

import java.io.IOException;
import java.net.URISyntaxException;

public class PodcastItemSpotifyController extends ItemSpotify
{
    public Show currentShow;

    @FXML
    public Label podcastDescription;
    @FXML
    public Label podcastName;
    @FXML
    public Label podcastPlayStatus;

    /**
     * helper method, to display podcast info
     */
    private void displayPodcastDescription() {
        //displays the Show info in string format
        podcastDescription.setText(currentShow.getDescription());
    }

    /**
     *  //displays song name
     */
    private void displayPodcastName() {
        //logic set The label to the the Show name for whatever Show is to be displayed
        podcastName.setText(currentShow.getName());
    }

    /**
     * displays album information
     * @throws IOException
     * @throws InterruptedException
     */
    @Override
    public void loadItem() throws IOException, InterruptedException, URISyntaxException {
        currentShow = this.apiInterface.getShow(mediaId);
        displayPodcastDescription();
        displayPodcastName();
    }


    /**
     * when user clickes the actually item itself, load the item's page
     * @throws IOException
     */
    @Override
    public void onItemButton() throws IOException, InterruptedException, URISyntaxException {
        this.changePageSpotifyItem("/org/example/jamyaps/show-item-page.fxml",  currentShow);
    }

}
