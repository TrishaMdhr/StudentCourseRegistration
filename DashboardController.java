package student.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;
import student.Session;

public class DashboardController {

    @FXML
    private void goToProfile(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/profile-view.fxml"));
        stage.setScene(new Scene(loader.load()));
    }

    @FXML
    private void goToRegisterCourse(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/register-course-view.fxml"));
        stage.setScene(new Scene(loader.load()));
    }

    @FXML
    private void goToViewCourses(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view-courses-view.fxml"));
        stage.setScene(new Scene(loader.load()));
    }

    @FXML
    private void logout(ActionEvent event) throws Exception {
        Session.setCurrentStudent(null);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/login-view.fxml"));
        stage.setScene(new Scene(loader.load()));
    }

    @FXML
    private void goToChartView(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/chart-view.fxml"));
        stage.setScene(new Scene(loader.load()));
    }


    @FXML
    private void exitApplication() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to exit?", ButtonType.YES, ButtonType.NO);
        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.YES) {
                System.exit(0);
            }
        });
    }}