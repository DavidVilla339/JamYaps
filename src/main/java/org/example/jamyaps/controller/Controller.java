package org.example.jamyaps.controller;

import javafx.stage.Stage;
import org.example.jamyaps.HibernateORM.entity.User;

public interface Controller {
    void setMainStage(Stage mainStage);
    Stage getMainStage();
    void setUser(User user);
    User getUser();
}
