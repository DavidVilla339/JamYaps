package org.example.jamyaps.controller.itemSpotify;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import org.example.jamyaps.HibernateORM.entity.Review;
import org.example.jamyaps.HibernateORM.entity.User;
import org.example.jamyaps.JamYapsApplication;
import org.example.jamyaps.SpotifyAPI.SpotifyApi;
import org.example.jamyaps.SpotifyAPI.models.ModelObjectSpotify;
import org.example.jamyaps.controller.Controller;
import org.example.jamyaps.controller.itemPageSpotify.ItemPageSpotify;
import org.example.jamyaps.controller.itemPageDB.UserItemPageController;

import java.io.IOException;
import java.net.URISyntaxException;

public abstract class ItemSpotify implements Controller {

    protected String mediaId;
    protected Stage mainStageStatic;
    protected final SpotifyApi apiInterface =  new SpotifyApi();
    protected User user;

    protected Label likedItemStatus;
    protected Label itemPlayedStatus;

    /**
     * getter and setter for mainStage
     * @param mainStage
     */
    public void setMainStage(Stage mainStage){mainStageStatic=mainStage;}
    public Stage getMainStage(){return mainStageStatic;}

    /**
     * getter and setter for media Id
     * @param mediaId
     */
    public void setMediaId(String mediaId){this.mediaId=mediaId;}
    public String getMediaId(){return mediaId;}

    /**
     * getter and seter for User object
     * @param user
     */
    public void setUser(User user){this.user=user;}
    public User getUser(){return user;}

//abstract method
    public abstract void loadItem() throws IOException, InterruptedException, URISyntaxException;
    public abstract void onItemButton() throws IOException, InterruptedException, URISyntaxException;


    /**
     * method to allow a page change to a page that inherits from ItemPageSpotify
     * method sets the user, stage, ModelObjectSpotify item, and sets a scene to the stage.
     * //method calls the loadItem method that eachy controller has to allow for the laoding of spefifc
     * data upon the page being loaded up
     * @param pageName
     * @param item
     * @throws IOException
     * @throws InterruptedException
     */
    public void changePageSpotifyItem(String pageName, ModelObjectSpotify item) throws IOException, InterruptedException, URISyntaxException {
        FXMLLoader fxmlLoader = new FXMLLoader(JamYapsApplication.class.getResource(pageName));
        Parent page = fxmlLoader.load();
        ItemPageSpotify pageController = fxmlLoader.getController();
        pageController.setMainStage(mainStageStatic);
        pageController.setUser(user);
        pageController.setItem(item);
        //added function call so that item page can display the info for the page
        pageController.loadItem();
        mainStageStatic.setScene(new Scene(page));
        mainStageStatic.show();
    }

    public void changePageReviewItem(String pageName, Review item)  throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(JamYapsApplication.class.getResource(pageName));
        Parent page = fxmlLoader.load();
        UserItemPageController pageController = fxmlLoader.getController();
        pageController.setMainStage(mainStageStatic);
        pageController.setUser(user);
        pageController.setItem(item);
        mainStageStatic.setScene(new Scene(page));
        mainStageStatic.show();
    }

}
