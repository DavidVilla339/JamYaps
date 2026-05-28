package org.example.jamyaps.controller.page;

import javafx.fxml.FXMLLoader;
import javafx.scene.layout.Pane;
import org.example.jamyaps.SpotifyAPI.SpotifyApi;
import org.example.jamyaps.controller.PageChangeController;
import org.example.jamyaps.controller.itemSpotify.ItemSpotify;

import java.io.IOException;
import java.net.URISyntaxException;

public abstract class ItemsPage extends PageChangeController {

    protected final SpotifyApi apiInterface =  new SpotifyApi();

    public Pane loadItem(String itemName, String itemId) throws IOException, InterruptedException, URISyntaxException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(itemName));
        Pane item = fxmlLoader.load();
        ItemSpotify itemSpotifyController = fxmlLoader.getController();
        itemSpotifyController.setMainStage(this.mainStageStatic);
        itemSpotifyController.setUser(this.user);
        itemSpotifyController.setMediaId(itemId);
        itemSpotifyController.loadItem();
        return item;
    }

}
