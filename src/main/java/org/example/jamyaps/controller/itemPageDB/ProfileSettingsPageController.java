package org.example.jamyaps.controller.itemPageDB;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.example.jamyaps.HibernateORM.dao.UserDAO;
import org.example.jamyaps.HibernateORM.entity.User;
import org.example.jamyaps.JamYapsApplication;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.jamyaps.controller.itemPageDB.ItemPageDB;

import java.io.IOException;

public class ProfileSettingsPageController extends ItemPageDB
{
    //view fields
    public Button passwordButton;
    public PasswordField passwordBox;
    public PasswordField confirmPasswordBox;
    public Button emailButton;
    public TextField emailBox;
    public TextField confirmEmailBox;
    public Button descriptionButton;
    public TextArea descriptionBox;
    public Label usernameLabel;
    public Label emailLabel;
    public Label bioLabel;

    //local fields
    public TextField userName;
    public TextField email;
    public TextField userBio;
    public Label passwordError;
    public Label emailError;
    private UserDAO userDAO = new UserDAO();



    /**
     * gets the text from the boxes, and sets them to Strings, checks if those string are empty, if not
     * and if both boxes contain the same password, then password gets updated in database.
     * displays error messages on screen if something went wrong
     */
    public void onChangePasswordButton() throws IOException {
        String changePassword = passwordBox.getText();
        String confirmPassword = confirmPasswordBox.getText();


        if(changePassword.isEmpty() || confirmPassword.isEmpty())
        {
            passwordError.setText("Please Input A Password For Both Fields");
        }
        else {
            if (changePassword.equals(confirmPassword)) {
                user.setUserPassword(confirmPassword);
                userDAO.update(user);
                passwordBox.clear();
                passwordError.setText("");

                confirmPasswordBox.clear();
                displayUser();
            } else {
                passwordError.setText("Confirm Password Does Not Match.Please Try Again");
            }
        }

    }

    /**
     * gets the text from the boxes, and sets them to Strings, checks if those string are empty, if not
     * and if both boxes contain the same email, then email gets updated in database.
     * displays error messages on screen if something went wrong
     */
    public void onChangeEmailButton()
    {
        String changeEmail = emailBox.getText();
        String confirmEmail = confirmEmailBox.getText();
        if(changeEmail.isEmpty() || confirmEmail.isEmpty())
        {
            emailError.setText("Please Input An Email For Both Fields");
        }
        else {
            if (changeEmail.equals(confirmEmail)) {
                user.setUserEmail(confirmEmail);
                userDAO.update(user);
                confirmEmailBox.clear();
                emailBox.clear();
                emailError.setText("");
                displayUser();
            } else {
                emailError.setText("Confirm Email Does Not Match.Please Try Again");
            }
        }

    }

    /**
     * clears description
     */
    public void onChangeDescriptionButton()
    {
        descriptionBox.clear();
    }

    /**
     * method to sign out user by taking the user back to log in page.
     * @throws IOException
     */
    public void onLogOutButton() throws IOException {
        this.changePage("/org/example/jamyaps/sign-in-page.fxml");
    }

    /**
     * method to display user info. is called by the loadItem method
     */
    private void displayUser()
    {
        emailLabel.setText(user.getUserEmail());
        usernameLabel.setText(user.getUserName());
        bioLabel.setText(user.toString());
    }

    /**
     * function that calls the displayUser method
     * @throws IOException
     * @throws InterruptedException
     */
    @Override
    public void loadItem() throws IOException, InterruptedException {
        displayUser();
    }

    /**
     * allows the function loadItem to be called upon the screen being displayed.
     * @throws IOException
     * @throws InterruptedException
     */
    @FXML
    public void initialize() throws IOException, InterruptedException {
        loadItem();
    }
}
