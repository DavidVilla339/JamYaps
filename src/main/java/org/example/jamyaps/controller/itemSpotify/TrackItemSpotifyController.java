/**
 * @author David Villas
 * Controller for an indivdual tracks item, displayed on various pages
 */
package org.example.jamyaps.controller.itemSpotify;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.example.jamyaps.HibernateORM.dao.LikedSongDAO;
import org.example.jamyaps.HibernateORM.entity.LikedSong;
import org.example.jamyaps.SpotifyAPI.models.modelObjects.Artist;
import org.example.jamyaps.SpotifyAPI.models.modelObjects.ArtistSimplified;
import org.example.jamyaps.SpotifyAPI.models.modelObjects.Track;
import java.io.IOException;
import java.net.URISyntaxException;

public class TrackItemSpotifyController extends ItemSpotify {

    public Track currentTrack;

    @FXML
    public Label songDescription;
    @FXML
    public Label songName;
    @FXML
    public Label songPlayStatus;
    public Label likeStatus;

    /**
     * used to displaySongDescription
     */
    private void displaySongDescription() {
        //displays song info as a discription
        String artistListNames = "";
        for (ArtistSimplified element: currentTrack.getArtists())
        {
            artistListNames += element.getName()+", ";
        }

        songDescription.setText("Album: "+ currentTrack.getAlbum().getName()+"\nArtist: "+
                artistListNames+"\nPopularity: "+currentTrack.getPopularity());
    }

    /**
     * displays song name
     */
    private void displaySongName() {
        //logic set The label to the the song name for whatever song is to be displayed here
        songName.setText(currentTrack.getName());
    }

    @Override
    public void loadItem() throws IOException, InterruptedException, URISyntaxException {
        currentTrack = this.apiInterface.getTrack(mediaId);
        displaySongName();
        displaySongDescription();
    }

    /**
     * method add the song in this item to the list of liked songs
     */
    public void onLikeButton() {
        LikedSong likedSong = new LikedSong();
        LikedSongDAO likedSongDAO = new LikedSongDAO();
        //set the user for liked song
        likedSong.setUser(this.user);
        //track id gets set in LikedSong object
        likedSong.setSongId(mediaId);

        likedSongDAO.create(likedSong);

        likeStatus.setText("Added to Likes");

    }

    /**
     * loads up this song's artists page
     * @throws IOException
     * @throws InterruptedException
     * @throws URISyntaxException
     */
    public void onOpenArtistPage() throws IOException, InterruptedException, URISyntaxException {

        //logic to add the song to the user's liked songs
        this.changePageSpotifyItem("/org/example/jamyaps/artist-item-page.fxml",  currentTrack.getArtists()[0]);
    }

    /**
     * when user clickes the actually item itself, load the item's page
     * @throws IOException
     */
    @Override
    public void onItemButton() throws IOException, InterruptedException, URISyntaxException {
        this.changePageSpotifyItem("/org/example/jamyaps/song-item-page.fxml",  currentTrack);
    }

    /**
     * plays the song
     * @throws IOException
     * @throws URISyntaxException
     * @throws InterruptedException
     */
    public void onPlayItemButton() throws IOException, URISyntaxException, InterruptedException {
        this.apiInterface.playTrack(currentTrack.getId());
    }
}
