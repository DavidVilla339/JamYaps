package org.example.jamyaps.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.example.jamyaps.HibernateORM.dao.UserDAO;
import org.example.jamyaps.HibernateORM.entity.User;


import java.io.IOException;

public class SignUpController extends PageChangeController
{

    @FXML
    private Label loginStatus;

    @FXML
    private TextField usernameInput;
    @FXML
    private PasswordField passwordInput;
    @FXML
    private TextField emailInput;

    @FXML
    public void onLogInButton() throws IOException {
       changePage("/org/example/jamyaps/sign-in-page.fxml");
    }

    @FXML
    public void onCreateAccountButton(ActionEvent actionEvent) throws IOException {

        String userName = usernameInput.getText();
        String password = passwordInput.getText();
        String email = emailInput.getText();

        if(userName.isEmpty() || password.isEmpty() || email.isEmpty()){
            //loginStatus.setText("Sign-Up Failed. Please Try Again.");
            return;
        }

        usernameInput.clear();
        emailInput.clear();
        passwordInput.clear();

        User currentUser = new User();
        UserDAO userDAO = new UserDAO();

        currentUser.setUserEmail(email);
        currentUser.setUserName(userName);
        currentUser.setUserPassword(password);

        User possibleUser = userDAO.findOneByEmail(email);

        if(possibleUser != null){
            //loginStatus.setText("You already have an account. Please log in.");
            return;
        }

        userDAO.create(currentUser);
        this.user =  currentUser;
        changePage("/org/example/jamyaps/main-page.fxml");
    }
}

