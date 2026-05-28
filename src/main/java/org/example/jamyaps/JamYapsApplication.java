package org.example.jamyaps;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import org.example.jamyaps.SpotifyAPI.AuthServer;
import org.example.jamyaps.controller.LogInController;

import javax.validation.constraints.Null;
import java.io.IOException;
import java.util.Objects;

public class JamYapsApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(JamYapsApplication.class.getResource("/org/example/jamyaps/sign-in-page.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1000, 750);

        // Set up the stage
        stage.setTitle("JamYaps");
        stage.getIcons().add(new Image(Objects.requireNonNull(getClass().getResourceAsStream("/Images/logo.png"))));

        LogInController temp = fxmlLoader.getController();
        //HomePageController temp = fxmlLoader.getController();
        temp.setMainStage(stage);

        stage.setScene(scene);
        stage.show();

    }

    @Override
    public void stop() throws Exception {
        super.stop();
        AuthServer.getInstance().stop();
    }
}
