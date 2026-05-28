package org.example.jamyaps.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.jamyaps.HibernateORM.entity.User;
import org.example.jamyaps.JamYapsApplication;

import java.io.IOException;

public class PageChangeController implements Controller {

    public static Stage mainStageStatic;
    public static Scene mainSceneStatic;
    public static User user;

    @Override
    public void setMainStage(Stage mainStage){
        mainStageStatic=mainStage;
        mainSceneStatic=mainStage.getScene(); //Stores the scene to keep it the same size
    }
    @Override
    public Stage getMainStage(){return mainStageStatic;}
    @Override
    public void setUser(User user) {this.user=user;}
    @Override
    public User getUser() {return this.user;}

    public void changePage(String pageName)  throws IOException{
        FXMLLoader fxmlLoader = new FXMLLoader(JamYapsApplication.class.getResource(pageName));
        Parent mainPage = fxmlLoader.load();

        Controller controller = fxmlLoader.getController();
        controller.setMainStage(mainStageStatic);
        controller.setUser(user);

        mainSceneStatic.setRoot(mainPage); //Changes the root to keep the size the same

        mainStageStatic.setWidth(1000);
        mainStageStatic.setHeight(750);
        //mainStageStatic.setScene(new Scene(mainPage));
        //mainStageStatic.show();
    }

    @FXML
    public void onHomeButton() throws IOException, InterruptedException {
        changePage("/org/example/jamyaps/main-page.fxml");
    }

    @FXML
    public void onTracksButton() throws IOException, InterruptedException {
        changePage("/org/example/jamyaps/song-page.fxml");
    }

    @FXML
    public void onTrendButton() throws IOException, InterruptedException {
        changePage("/org/example/jamyaps/trendpage-view");
    }

    @FXML
    public void onAlbumButton() throws IOException, InterruptedException {
        changePage("/org/example/jamyaps/album-page.fxml");
    }

    @FXML
    public void onPodcastButton() throws IOException, InterruptedException {
        changePage("/org/example/jamyaps/podcast-page.fxml");
    }

    @FXML
    public void onArtistButton() throws IOException, InterruptedException {
        changePage("/org/example/jamyaps/artist-page.fxml");
    }
    @FXML
    public void onProfileButton() throws IOException, InterruptedException {
        changePage("/org/example/jamyaps/user-page.fxml");
    }

    @FXML
    public void onSettingsButton() throws IOException {
        changePage("/org/example/jamyaps/settings-page.fxml");
    }
}
