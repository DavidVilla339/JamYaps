/**
 * @author David Villas
 * Abstract class that connects all the item controllers, contaisn several abstract classes
 * to allow sub-classes to implment common features acrooss all items
 */
package org.example.jamyaps.controller.itemPageSpotify;

import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import org.example.jamyaps.HibernateORM.dao.ReviewDAO;
import org.example.jamyaps.HibernateORM.entity.Review;
import org.example.jamyaps.HibernateORM.entity.Review;
import org.example.jamyaps.HibernateORM.entity.User;
import org.example.jamyaps.SpotifyAPI.SpotifyApi;
import org.example.jamyaps.SpotifyAPI.models.ModelObjectSpotify;
import org.example.jamyaps.controller.PageChangeController;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.List;

public abstract class ItemPageSpotify extends PageChangeController {

    //fields
    protected static ModelObjectSpotify item;
    protected final SpotifyApi apiInterface =  new SpotifyApi();
    protected final ReviewDAO reviewDAO = new ReviewDAO();

    protected Label likedItemStatus;
    protected Label itemPlayedStatus;

    /**
     * getter and settert for ModelObjectSpotify item object
     * @param item
     */
    public void setItem(ModelObjectSpotify item){this.item=item;}
    public ModelObjectSpotify getItem(){return item;}

    /**
     * abstract methods
     * @throws IOException
     * @throws InterruptedException
     * @throws URISyntaxException
     */
    public abstract void loadItem() throws IOException, InterruptedException, URISyntaxException;
    public abstract void loadReviews() throws IOException, InterruptedException;

}
