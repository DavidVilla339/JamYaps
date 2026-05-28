 /**
 * @author David Villas
 * Controller for an indivdual album item, displayed on various pages
 */
package org.example.jamyaps.controller.itemSpotify;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.example.jamyaps.SpotifyAPI.models.modelObjects.Album;
import org.example.jamyaps.SpotifyAPI.models.modelObjects.ArtistSimplified;

import java.io.IOException;
import java.net.URISyntaxException;

 public class AlbumItemSpotifyController extends ItemSpotify {

    public Album currentAlbum;

    @FXML
    public Label albumDescription;
    @FXML
    public Label albumName;
    @FXML
    public Label albumArtist;

    /**
     * loads info needed for controller operations, sets the current album based on what the id is
     * calls helper functions to display album information
     */
    public void loadItem() throws IOException, InterruptedException, URISyntaxException {
        currentAlbum = this.apiInterface.getAlbum(this.mediaId);
        displayAlbumName();
        displayAlbumDescription();
    }

     /**
      * displays info for an album description
      */
    private void displayAlbumDescription() {
        //displays song info as a discription
        String artistListNames = "";
        for (ArtistSimplified element: currentAlbum.getArtists())
        {
            artistListNames += element.getName()+", ";
        }
        albumDescription.setText("Release Date: "+currentAlbum.getReleaseDate());
        albumArtist.setText(artistListNames);
    }

     /**
      * displays albumName
      */
    private void displayAlbumName() {
        albumName.setText(currentAlbum.getName());
    }


    /**
     * when user clickes the actually item itself, load the item's page
     * @throws IOException
     */
    @Override
    public void onItemButton() throws IOException, InterruptedException, URISyntaxException {
        this.changePageSpotifyItem("/org/example/jamyaps/album-item-page.fxml",  currentAlbum);
    }


}
