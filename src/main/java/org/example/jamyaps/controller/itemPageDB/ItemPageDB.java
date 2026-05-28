package org.example.jamyaps.controller.itemPageDB;


import javafx.scene.control.Label;
import org.example.jamyaps.HibernateORM.dao.ReviewDAO;
import org.example.jamyaps.HibernateORM.dao.UserDAO;
import org.example.jamyaps.HibernateORM.entity.ModelObjectDB;
import org.example.jamyaps.controller.PageChangeController;

import java.io.IOException;

public abstract class ItemPageDB extends PageChangeController {

    //fields
    protected ModelObjectDB item;
    protected final ReviewDAO reviewDAO = new ReviewDAO();
    protected final UserDAO userDAO = new UserDAO();

    protected Label likedItemStatus;
    protected Label itemPlayedStatus;

    /**
     * getters and setters for a ModelObjectDb object
     * @param item
     */
    public void setItem(ModelObjectDB item){this.item=item;}
    public ModelObjectDB getItem(){return item;}

    //abstract method
    public abstract void loadItem() throws IOException, InterruptedException;

}
