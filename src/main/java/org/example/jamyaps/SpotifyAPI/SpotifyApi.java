package org.example.jamyaps.SpotifyAPI;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sun.net.httpserver.HttpServer;
import org.example.jamyaps.SpotifyAPI.enums.ModelObjectTypes;
import org.example.jamyaps.SpotifyAPI.httpManagers.HttpManager;
import org.example.jamyaps.SpotifyAPI.httpManagers.SpotifyHttpManager;
import org.example.jamyaps.SpotifyAPI.models.modelObjects.*;
import org.example.jamyaps.SpotifyAPI.models.modelObjects.credentials.ApplicationCredentials;
import org.example.jamyaps.SpotifyAPI.models.modelObjects.credentials.ClientCredentials;
import org.example.jamyaps.SpotifyAPI.requests.Request;
import org.example.jamyaps.SpotifyAPI.requests.requestsObjects.*;
import org.example.jamyaps.SpotifyAPI.requests.requestsObjects.credentials.GetApplicationCredentials;
import org.example.jamyaps.SpotifyAPI.requests.requestsObjects.credentials.GetClientCode;
import org.example.jamyaps.SpotifyAPI.requests.requestsObjects.credentials.GetClientCredentials;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URISyntaxException;
import java.util.concurrent.atomic.AtomicReference;

/**
 * @author Maryna Korolova rpg461
 * Main API class that provides access to various Spotify endpoints.
 * Handles authentication, token management, and data retrieval for tracks, albums, artists, shows, and episodes.
 */
public class SpotifyApi {

    /**
     * Stores application credentials, including access token and expiration time.
     */
    private ApplicationCredentials applicationCredentials = new ApplicationCredentials.Builder().build();

    /**
     * Stores user/client credentials, including access token and expiration time.
     */
    private ClientCredentials clientCredentials = new ClientCredentials.Builder().build();

    /**
     * HTTP manager responsible for executing API requests.
     */
    private HttpManager httpManager = new SpotifyHttpManager();


    /**
     * Retrieves a valid access token.
     * If a non-expired token is already available, it will be reused.
     * Otherwise, a new one will be requested from the Spotify API.
     *
     * @return a valid access token as a String
     * @throws IOException if an I/O error occurs
     * @throws InterruptedException if the request is interrupted
     */
    public String getApplicationAccessToken() throws IOException, InterruptedException, URISyntaxException {

        if (applicationCredentials.getAccessToken() != null &&
                System.currentTimeMillis() < applicationCredentials.getExpirationTime()) {
            return applicationCredentials.getAccessToken();
        }

        Request<GetApplicationCredentials> addApplicationCredentials = new GetApplicationCredentials.Builder().build();
        String responseString = addApplicationCredentials.execute();

        if (responseString == null || responseString.isEmpty()) {
            throw new IllegalStateException("Response body is empty");
        }

        JsonObject response = JsonParser.parseString(responseString).getAsJsonObject();
        this.applicationCredentials = new ApplicationCredentials.JsonParser().createModelObject(response);
        return applicationCredentials.getAccessToken();
    }

    private String getClientCode() throws IOException, URISyntaxException, InterruptedException {
        AuthServer authServer = AuthServer.getInstance();
        Request<GetClientCode> request = new GetClientCode.Builder().build();
        request.execute();
        return authServer.waitForCode();
    }

    public String getClientAccessToken() throws IOException, InterruptedException, URISyntaxException {

        if (clientCredentials.getAccessToken() != null &&
                System.currentTimeMillis() < clientCredentials.getExpirationTime()) {
            return clientCredentials.getAccessToken();
        }

        Request<GetClientCredentials> request = new GetClientCredentials.Builder()
                .setCode(getClientCode())
                .build();

        String responseString = request.execute();
        System.out.println(responseString);
        if (responseString == null || responseString.isEmpty())  return null;

        JsonObject response = JsonParser.parseString(responseString).getAsJsonObject();
        this.clientCredentials = new ClientCredentials.JsonParser().createModelObject(response);
        return clientCredentials.getAccessToken();
    }

    /**
     * Fetches information about a specific track by its Spotify ID.
     *
     * @param trackId the Spotify ID of the track
     * @return a {@link Track} object or null if the response is empty
     */
    public Track getTrack(String trackId) throws IOException, InterruptedException, URISyntaxException {
        Request<GetTrack> request = new GetTrack.Builder(getApplicationAccessToken())
                .setHttpManager(httpManager)
                .setId(trackId)
                .build();

        String responseString = request.execute();
        if (responseString == null || responseString.isEmpty()) return null;

        JsonObject response = JsonParser.parseString(responseString).getAsJsonObject();
        return new Track.JsonParser().createModelObject(response);
    }

    /**
     * Fetches information about a specific album by its Spotify ID.
     *
     * @param albumId the Spotify ID of the album
     * @return an {@link Album} object or null if the response is empty
     */
    public Album getAlbum(String albumId) throws IOException, InterruptedException, URISyntaxException {
        Request<GetAlbum> request = new GetAlbum.Builder(getApplicationAccessToken())
                .setHttpManager(httpManager)
                .setId(albumId)
                .build();

        String responseString = request.execute();
        if (responseString == null || responseString.isEmpty()) return null;

        JsonObject response = JsonParser.parseString(responseString).getAsJsonObject();
        return new Album.JsonParser().createModelObject(response);
    }

    /**
     * Fetches information about a specific artist by their Spotify ID.
     *
     * @param artistId the Spotify ID of the artist
     * @return an {@link Artist} object or null if the response is empty
     */
    public Artist getArtist(String artistId) throws IOException, InterruptedException, URISyntaxException {
        Request<GetArtist> request = new GetArtist.Builder(getApplicationAccessToken())
                .setHttpManager(httpManager)
                .setId(artistId)
                .build();

        String responseString = request.execute();
        if (responseString == null || responseString.isEmpty()) return null;

        JsonObject response = JsonParser.parseString(responseString).getAsJsonObject();
        return new Artist.JsonParser().createModelObject(response);
    }

    /**
     * Fetches information about a specific podcast episode by its Spotify ID.
     *
     * @param episodeId the Spotify ID of the episode
     * @return an {@link Episode} object or null if the response is empty
     */
    public Episode getEpisode(String episodeId) throws IOException, InterruptedException, URISyntaxException {
        Request<GetEpisode> request = new GetEpisode.Builder(getApplicationAccessToken())
                .setHttpManager(httpManager)
                .setId(episodeId)
                .build();

        String responseString = request.execute();
        if (responseString == null || responseString.isEmpty()) return null;

        JsonObject response = JsonParser.parseString(responseString).getAsJsonObject();
        return new Episode.JsonParser().createModelObject(response);
    }

    /**
     * Fetches information about a specific podcast show by its Spotify ID.
     *
     * @param showId the Spotify ID of the show
     * @return a {@link Show} object or null if the response is empty
     */
    public Show getShow(String showId) throws IOException, InterruptedException, URISyntaxException {
        Request<GetShow> request = new GetShow.Builder(getApplicationAccessToken())
                .setHttpManager(httpManager)
                .setId(showId)
                .build();

        String responseString = request.execute();
        if (responseString == null || responseString.isEmpty()) return null;

        JsonObject response = JsonParser.parseString(responseString).getAsJsonObject();
        return new Show.JsonParser().createModelObject(response);
    }

    /**
     * Retrieves a paginated list of episodes for a given show.
     *
     * @param showId the Spotify ID of the show
     * @return a {@link Paging} object containing {@link Episode} items
     */
    public Paging<Episode> getShowEpisodes(String showId) throws IOException, InterruptedException, URISyntaxException {
        Request<GetShowsEpisodes> request = new GetShowsEpisodes.Builder(getApplicationAccessToken())
                .setId(showId)
                .setHttpManager(httpManager)
                .build();

        String responseString = request.execute();
        if (responseString == null || responseString.isEmpty()) return null;

        JsonObject response = JsonParser.parseString(responseString).getAsJsonObject();
        return new Paging.JsonParser<Episode>(new Episode.JsonParser()).createModelObject(response);
    }

    /**
     * Retrieves the top tracks of a specific artist.
     *
     * @param artistId the Spotify ID of the artist
     * @return an array of {@link Track} objects representing the artist's top tracks
     */
    public Track[] getArtistsTopTrack(String artistId) throws IOException, InterruptedException, URISyntaxException {
        Request<GetArtistsTopTracks> request = new GetArtistsTopTracks.Builder(getApplicationAccessToken())
                .setId(artistId)
                .setHttpManager(httpManager)
                .build();

        String responseString = request.execute();
        if (responseString == null || responseString.isEmpty()) return null;

        JsonArray response = JsonParser.parseString(responseString).getAsJsonArray();
        return new Track.JsonParser().createModelObjectArray(response);
    }

    /**
     * Retrieves a paginated list of albums for a specific artist.
     *
     * @param artistId the Spotify ID of the artist
     * @return a {@link Paging} object containing {@link Album} items
     */
    public Paging<Album> getArtistsAlbums(String artistId) throws IOException, InterruptedException, URISyntaxException {
        Request<GetArtistsAlbums> request = new GetArtistsAlbums.Builder(getApplicationAccessToken())
                .setId(artistId)
                .setHttpManager(httpManager)
                .build();

        String responseString = request.execute();
        if (responseString == null || responseString.isEmpty()) return null;

        JsonObject response = JsonParser.parseString(responseString).getAsJsonObject();
        return new Paging.JsonParser<Album>(new Album.JsonParser()).createModelObject(response);
    }

    /**
     * Retrieves a paginated list of tracks for a specific album.
     *
     * @param albumId the Spotify ID of the album
     * @return a {@link Paging} object containing {@link Track} items
     */
    public Paging<Track> getAlbumsTracks(String albumId) throws IOException, InterruptedException, URISyntaxException {
        Request<GetAlbumsTracks> request = new GetAlbumsTracks.Builder(getApplicationAccessToken())
                .setId(albumId)
                .setHttpManager(httpManager)
                .build();
        String responseString = request.execute();
        if (responseString == null || responseString.isEmpty()) return null;

        JsonObject response = JsonParser.parseString(responseString).getAsJsonObject();
        return new Paging.JsonParser<Track>(new Track.JsonParser()).createModelObject(response);
    }

    /**
     * Retrieves a list of recommended tracks based on a fixed genre filter.
     *
     * @return a {@link Paging} object containing {@link Track} recommendation items
     * @throws IOException           if an I/O error occurs during the request
     * @throws InterruptedException  if the request execution is interrupted
     */
    public Paging<Track> getTrackRecommendations() throws IOException, InterruptedException, URISyntaxException {
        Request<Search> request = new Search.Builder(getApplicationAccessToken())
                .setHttpManager(httpManager)
                .setQuery("genre:pop")
                .setType(String.valueOf(ModelObjectTypes.TRACK.getType()))
                .setLimit("20")
                .build();

        String responseString = request.execute();
        if (responseString == null || responseString.isEmpty()) return null;

        JsonObject response = JsonParser.parseString(responseString).getAsJsonObject().getAsJsonObject("tracks");
        return new Paging.JsonParser<Track>(new Track.JsonParser()).createModelObject(response);
    }

    /**
     * Retrieves a list of recommended albums based on a fixed genre filter.
     *
     * @return a {@link Paging} object containing {@link Album} recommendation items
     * @throws IOException           if an I/O error occurs during the request
     * @throws InterruptedException  if the request execution is interrupted
     */
    public Paging<Album> getAlbumRecommendations() throws IOException, InterruptedException, URISyntaxException {
        Request<Search> request = new Search.Builder(getApplicationAccessToken())
                .setHttpManager(httpManager)
                .setQuery("genre:pop")
                .setType(String.valueOf(ModelObjectTypes.ALBUM.getType()))
                .setLimit("20")
                .build();

        String responseString = request.execute();
        if (responseString == null || responseString.isEmpty()) return null;

        JsonObject response = JsonParser.parseString(responseString).getAsJsonObject().getAsJsonObject("albums");
        return new Paging.JsonParser<Album>(new Album.JsonParser()).createModelObject(response);
    }

    /**
     * Retrieves a list of recommended shows based on a fixed genre filter.
     *
     * @return a {@link Paging} object containing {@link Show} recommendation items
     * @throws IOException           if an I/O error occurs during the request
     * @throws InterruptedException  if the request execution is interrupted
     */
    public Paging<Show> getShowRecommendations() throws IOException, InterruptedException, URISyntaxException {
        Request<Search> request = new Search.Builder(getApplicationAccessToken())
                .setHttpManager(httpManager)
                .setQuery("genre:pop")
                .setType(String.valueOf(ModelObjectTypes.SHOW.getType()))
                .setLimit("20")
                .build();

        String responseString = request.execute();
        if (responseString == null || responseString.isEmpty()) return null;

        JsonObject response = JsonParser.parseString(responseString).getAsJsonObject().getAsJsonObject("shows");
        return new Paging.JsonParser<Show>(new Show.JsonParser()).createModelObject(response);
    }

    /**
     * Retrieves a list of recommended artists based on a fixed genre filter.
     *
     * @return a {@link Paging} object containing {@link Artist} recommendation items
     * @throws IOException           if an I/O error occurs during the request
     * @throws InterruptedException  if the request execution is interrupted
     */
    public Paging<Artist> getArtistRecommendations() throws IOException, InterruptedException, URISyntaxException {
        Request<Search> request = new Search.Builder(getApplicationAccessToken())
                .setHttpManager(httpManager)
                .setQuery("genre:pop")
                .setType(String.valueOf(ModelObjectTypes.ARTIST.getType()))
                .setLimit("20")
                .build();

        String responseString = request.execute();
        System.out.println(responseString);
        if (responseString == null || responseString.isEmpty()) return null;

        JsonObject response = JsonParser.parseString(responseString).getAsJsonObject().getAsJsonObject("artists");
        return new Paging.JsonParser<Artist>(new Artist.JsonParser()).createModelObject(response);
    }

    /**
     * Searches for tracks using the given query string.
     *
     * @param query the search keywords to use
     * @return a {@link Paging} object containing {@link Track} search results
     * @throws IOException           if an I/O error occurs during the request
     * @throws InterruptedException  if the request execution is interrupted
     */
    public Paging<Track> trackSearch(String query) throws IOException, InterruptedException, URISyntaxException {
        Request<Search> request = new Search.Builder(getApplicationAccessToken())
                .setHttpManager(httpManager)
                .setQuery(query)
                .setType(String.valueOf(ModelObjectTypes.TRACK.getType()))
                .setLimit("20")
                .build();

        String responseString = request.execute();
        if (responseString == null || responseString.isEmpty()) return null;

        JsonObject response = JsonParser.parseString(responseString).getAsJsonObject().getAsJsonObject("tracks");
        return new Paging.JsonParser<Track>(new Track.JsonParser()).createModelObject(response);
    }


    public Device getActiveDevice() throws IOException, URISyntaxException, InterruptedException {

        Request<GetDevices> request = new GetDevices.Builder(clientCredentials.getAccessToken()).build();
        String responseString = request.execute();

        if (responseString == null || responseString.isEmpty()) return null;

        JsonArray devicesJson = JsonParser.parseString(responseString).getAsJsonObject().getAsJsonArray("devices");
        Device[] devices = new Device.JsonParser().createModelObjectArray(devicesJson);

        for  (Device device : devices) if(device.getActive() == true) return device;
        return null;
    }

    public boolean playTrack(String trackId) throws IOException, URISyntaxException, InterruptedException {
        Request<PlaySong> request = new PlaySong.Builder(getClientAccessToken())
                .setTrackId(trackId)
                .build();
        String responseString = request.execute();
        System.out.println(responseString);
        return true;
    }

}