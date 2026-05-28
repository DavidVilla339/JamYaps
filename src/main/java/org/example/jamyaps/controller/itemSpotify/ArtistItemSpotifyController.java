/**
 * @author David Villas
 * Controller for an indivdual artists item, displayed on various pages
 */
package org.example.jamyaps.controller.itemSpotify;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.example.jamyaps.SpotifyAPI.models.modelObjects.Artist;
import java.io.IOException;
import java.net.URISyntaxException;
import java.text.DecimalFormat;

public class ArtistItemSpotifyController extends ItemSpotify {

    public Artist currentArtist;

    @FXML
    public Label artistDescription;
    @FXML
    public Label artistName;



    /**
     * displays info for an artist description
     */
    private void displayAritstDescription()
    {
        //logic set The label to the the songDescription for whatever song is to be displayed here
        //might want to retrive a spefic song object perhaps? having a spefic song will make the process easier
        //since ill be able to consistently load the same data across pages
        DecimalFormat decimalFormat = new DecimalFormat("#,###.##");
        artistDescription.setText("Followers: "+decimalFormat.format(currentArtist.getFollowers().getTotal())+"\nGenre: "+
                currentArtist.getGenres()+"\nPopularity: "+currentArtist.getPopularity());
    }

    /**
     *  //displays Artists name
     */
    private void displayArtistName()
    {
        //sets the name of the artists to be displayed.#Note to maryna, there is no getter for
        //artists name, is it possible to add?
        artistName.setText(currentArtist.getName());
        //artistName.setText("wdnjhwdjh");
    }

    /**
     * loads info needed for controller operations, sets the current artist based on what the id is
     * calls helper functions to display album information
     */
    @Override
    public void loadItem() throws IOException, InterruptedException, URISyntaxException {
        currentArtist = this.apiInterface.getArtist(this.mediaId);
        displayArtistName();
        displayAritstDescription();
    }

    /**
     * when user clickes the actually item itself, load the item's page
     * @throws IOException
     */
    @Override
    public void onItemButton() throws IOException, InterruptedException, URISyntaxException {
        this.changePageSpotifyItem("/org/example/jamyaps/artist-item-page.fxml",  currentArtist);
    }


}


