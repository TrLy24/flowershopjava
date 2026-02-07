package com.example.flowershopapp;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import org.mindrot.jbcrypt.BCrypt;

import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Controller  implements Initializable {
    @FXML
    private Hyperlink create_acc;

    @FXML
    private Hyperlink login_acc;

    @FXML
    private Button login_bnt;

    @FXML
    private PasswordField password;

    @FXML
    private TextField su_email;

    @FXML
    private PasswordField su_password;

    @FXML
    private Button su_signup;

    @FXML
    private TextField su_username;

    @FXML
    private TextField username;
    @FXML
    private AnchorPane login_form;
    @FXML
    private AnchorPane signup_form;
    private Connection connect;
    private Statement statement;
    private ResultSet result;
    private PreparedStatement prepare;


    public void changeForm(ActionEvent event) {
        if (event.getSource() == create_acc) {
            signup_form.setVisible(true);
            login_form.setVisible(false);
        } else if (event.getSource() == login_acc) {
            login_form.setVisible(true);
            signup_form.setVisible(false);
        }
    }
    public  void login () {
        try {
            if (username.getText().isBlank() == false && password.getText().isBlank() == false) {

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Information Message");
                alert.setHeaderText(null);
                alert.setContentText("Successfully logged in!");
                alert.showAndWait();
                login_form.getScene().getWindow();
                validateLogin();
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Wrong Username/Password");
                alert.showAndWait();
            }

        }catch(Exception e) {e.printStackTrace();

        }
    }
    public void validateLogin(){
        Database database = new Database();
        connect  = database.connectDB();

        String query = "Select * From admin Where username = '"+username.getText()+"'";
        try {
            Statement statement = connect.createStatement();
            ResultSet queryResult = statement.executeQuery(query);

            while (queryResult.next()) {
                String pass = queryResult.getString("password");
                if (BCrypt.checkpw(password.getText(), pass)) {
                    login_form.getScene().getWindow().hide();

                    Parent root = FXMLLoader.load(getClass().getResource("Dashboard.fxml"));
                    Stage stage = new Stage();
                    Scene scene = new Scene(root);
                    stage.initStyle(StageStyle.TRANSPARENT);
                    stage.setScene(scene);

                    stage.show();
                }
        }
    }catch (Exception e){e.printStackTrace();}
}

    public void signup (){
        if(!su_username.getText().isBlank() && isValidPassword(su_password.getText()) && isValidEmail(su_email.getText())) {
            Database database = new Database();
            Connection connection = database.connectDB();
            try {
                String query = "INSERT INTO admin (username , password, email) VALUES (?, ?, ?) ";

                String pass = BCrypt.hashpw(su_password.getText(), BCrypt.gensalt());

                PreparedStatement prepare = connection.prepareStatement(query);
                prepare.setString(1, su_username.getText());
                prepare.setString(2, pass);
                prepare.setString(3, su_email.getText());
                prepare.executeUpdate();

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Message");
                alert.setHeaderText(null);
                alert.setContentText("Successfully create new account!");

                alert.showAndWait();

                su_username.setText("");
                su_password.setText("");
                su_email.setText("");

            } catch (SQLException e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Enter all field blanks!");
                alert.showAndWait();
            }

        }else {
            if (su_username.getText().isBlank() || su_password.getText().isBlank()) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Enter all field blanks!");
                alert.showAndWait();
            } else if (!isValidEmail(su_email.getText())) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Invalid email address!");
                alert.showAndWait();
            } else if (!isValidPassword(su_password.getText())) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Password must be between 8 and 12 characters and contain at least one letter and one number.");
                alert.showAndWait();
            }
        }
    }
    private boolean isValidEmail(String email) {
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        Pattern pattern = Pattern.compile(emailRegex);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }
    private boolean isValidPassword(String password) {
        // Minimum length of 8 characters, maximum length of 12 characters
        // Must contain at least one letter and one number
        String passwordRegex = "^(?=.*[a-zA-Z])(?=.*\\d).{8,12}$";
        Pattern pattern = Pattern.compile(passwordRegex);
        Matcher matcher = pattern.matcher(password);
        return matcher.matches();
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
}