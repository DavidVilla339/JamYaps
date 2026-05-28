package org.example.jamyaps.controller.itemDB;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import org.example.jamyaps.HibernateORM.entity.ModelObjectDB;
import org.example.jamyaps.HibernateORM.entity.User;
import org.example.jamyaps.JamYapsApplication;
import org.example.jamyaps.controller.Controller;
import org.example.jamyaps.controller.itemPageDB.ItemPageDB;


import java.io.IOException;

public abstract class ItemDB implements Controller {

    protected static long reviewId;
    protected Stage mainStageStatic;
    protected User user;


    /**
     * getter and setter for the ItemDb
     * @param mainStage
     */
    public void setMainStage(Stage mainStage){mainStageStatic=mainStage;}
    public Stage getMainStage(){return mainStageStatic;}

    /**
     * getter and setter for the mediaId and the review id
     * @param mediaId
     */
    public void setId(Long mediaId){this.reviewId =mediaId;}
    public Long getReviewId(){return reviewId;}

    public void setUser(User user){this.user=user;}
    public User getUser(){return user;}

    //abstract methods
    public abstract void loadItem() throws IOException, InterruptedException;
    public abstract void onItemButton() throws IOException, InterruptedException;

    /**
     * method to allow a page change to a page that inherits from ItemPageDb
     * method sets the user, stage, ModelObjectDb item, and sets a scene to the stage.
     * //method calls the loadItem method that eachy controller has to allow for the laoding of spefifc
     * data upon the page being loaded up
     * @param pageName
     * @param item
     * @throws IOException
     * @throws InterruptedException
     */
    public void changePage(String pageName, ModelObjectDB item) throws IOException, InterruptedException {
        FXMLLoader fxmlLoader = new FXMLLoader(JamYapsApplication.class.getResource(pageName));
        Parent page = fxmlLoader.load();
        ItemPageDB pageController = fxmlLoader.getController();
        pageController.setMainStage(mainStageStatic);
        pageController.setUser(user);
        pageController.setItem(item);
        pageController.loadItem();
        mainStageStatic.setScene(new Scene(page));
        mainStageStatic.show();
    }

}
