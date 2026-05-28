package org.example.jamyaps.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.example.jamyaps.HibernateORM.dao.UserDAO;
import org.example.jamyaps.HibernateORM.entity.User;


import java.io.IOException;


public class LogInController extends PageChangeController {

    public Label error;
    @FXML
    private Label loginStatus;

    @FXML
    private TextField usernameInput;
    @FXML
    private PasswordField passwordInput;

    @FXML
    public void onSignUpButton(ActionEvent actionEvent) throws IOException {
        changePage("/org/example/jamyaps/sign-up-page.fxml");
    }

    @FXML
    public void onLogInButton(ActionEvent actionEvent) throws IOException {

        String email = usernameInput.getText();
        String password = passwordInput.getText();

        if( password.isEmpty() || email.isEmpty()){
            System.out.println("Login Failed. Please Try Again.");
            error.setText("Login Failed. Please Try Again.");
            return;

        }

        usernameInput.clear();
        passwordInput.clear();

        UserDAO userDAO = new UserDAO();
        User currentUser = userDAO.findOneByEmail(email);


        if(currentUser == null){
            System.out.println("Login Failed. There is no such user. Please Sign Up.");
            error.setText("Login Failed. There is no such user. Please Sign Up.");
            return;
        }

        if(currentUser.getUserPassword().equals(password)) {
            this.user =  currentUser;
            changePage("/org/example/jamyaps/main-page.fxml");
        }
        else {
            System.out.println("Incorrect Password. Please Try Again");
            error.setText("Incorrect Password. Please Try Again");
        }
    }
}
