package org.example.jamyaps.controller;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.jamyaps.HibernateORM.dao.ReviewDAO;
import org.example.jamyaps.HibernateORM.dao.UserDAO;
import org.example.jamyaps.HibernateORM.entity.Review;
import org.example.jamyaps.HibernateORM.entity.User;
import org.example.jamyaps.HibernateORM.entity.enums.TargetType;
import org.example.jamyaps.JamYapsApplication;
import org.example.jamyaps.SpotifyAPI.enums.ModelObjectTypes;
import org.example.jamyaps.SpotifyAPI.models.AbstractModelObjectSpotify;
import org.example.jamyaps.SpotifyAPI.models.ModelObjectSpotify;
import org.example.jamyaps.SpotifyAPI.models.modelObjects.Album;
import org.example.jamyaps.SpotifyAPI.models.modelObjects.Artist;
import org.example.jamyaps.SpotifyAPI.models.modelObjects.Show;
import org.example.jamyaps.SpotifyAPI.models.modelObjects.Track;
import org.example.jamyaps.controller.itemPageSpotify.ItemPageSpotify;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Date;

public class AddReviewController extends PageChangeController
{
    public static Stage mainStageStatic;
    public User user;
    public TextArea bodyInput;
    public TextField titleInput;
    public TextField scoreInput;
    private Track currentTrack;
    private Album currentAlbum;
    private Artist currentArtist;
    private Show currentShow;
    private String typeOfReview;
    private ModelObjectSpotify modelObject;

    @Override
    public void setMainStage(Stage mainStage){mainStageStatic=mainStage;}
    @Override
    public Stage getMainStage(){return mainStageStatic;}
    @Override
    public void setUser(User user) {this.user=user;}
    @Override
    public User getUser() {return null;}

    Review addedReview = new Review();

    private ReviewDAO reviewDAO= new ReviewDAO();

    public void setModelObject(String typeOfReview, ModelObjectSpotify modelObject )
    {
        this.modelObject = modelObject;
        this.typeOfReview = typeOfReview;
        if(this.typeOfReview.equals("TRACK"))
        {
            currentTrack = (Track)modelObject;
            addedReview.setTargetType(TargetType.TRACK);
            addedReview.setTargetId(currentTrack.getId());
        }
        else if(this.typeOfReview.equals("ALBUM"))
        {
            currentAlbum = (Album)modelObject;
            addedReview.setTargetType(TargetType.ALBUM);
            addedReview.setTargetId(currentAlbum.getId());
        }
        else if(this.typeOfReview.equals("ARTIST"))
        {
            currentArtist = (Artist)modelObject;
            addedReview.setTargetType(TargetType.ARTIST);
            addedReview.setTargetId(currentArtist.getId());
        }
        else if(this.typeOfReview.equals("SHOW"))
        {
            currentShow = (Show)modelObject;
            addedReview.setTargetType(TargetType.SHOW);
            addedReview.setTargetId(currentShow.getId());
        }
    }

    public void onSubmitReviewButton() throws IOException, URISyntaxException, InterruptedException {
        String review = bodyInput.getText();

        addedReview.setUser(user);
        addedReview.setRating(Float.parseFloat(scoreInput.getText()));
        addedReview.setReview(review);
        addedReview.setCreateDate(new Date());
        reviewDAO.create(addedReview);
        bodyInput.clear();


        if(this.typeOfReview.equals("TRACK"))
        {
          changePageSpotifyItem("/org/example/jamyaps/song-item-page.fxml",currentTrack);
        }
        else if(this.typeOfReview.equals("ALBUM"))
        {
            changePageSpotifyItem("/org/example/jamyaps/album-item-page.fxml",currentAlbum);
        }
        else if(this.typeOfReview.equals("ARTIST"))
        {
            changePageSpotifyItem("/org/example/jamyaps/artist-item-page.fxml",currentArtist);
        }
        else if(this.typeOfReview.equals("SHOW"))
        {
            changePageSpotifyItem("/org/example/jamyaps/show-item-page.fxml",currentShow);
        }

    }

    public void changePageSpotifyItem(String pageName, ModelObjectSpotify item) throws IOException, InterruptedException, URISyntaxException {
        FXMLLoader fxmlLoader = new FXMLLoader(JamYapsApplication.class.getResource(pageName));
        Parent page = fxmlLoader.load();
        ItemPageSpotify pageController = fxmlLoader.getController();
        pageController.setMainStage(mainStageStatic);
        pageController.setUser(user);
        pageController.setItem(item);
        pageController.loadItem();
        mainStageStatic.setScene(new Scene(page));
        mainStageStatic.show();
    }





}
