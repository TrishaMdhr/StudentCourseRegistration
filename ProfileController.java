package student.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import student.Session;
import student.model.Student;
import student.util.StudentDataIO;

import java.net.URL;

public class ProfileController {

    @FXML
    private AnchorPane profilePane; // This must match fx:id in FXML

    @FXML
    private TextField nameField;

    @FXML
    private TextField emailField;

    @FXML
    private TextField programField;

    @FXML
    private TextField semesterField;

    @FXML
    private void initialize() {
        Student student = Session.getCurrentStudent();
        if (student != null) {
            nameField.setText(student.getName());
            emailField.setText(student.getEmail());
            programField.setText(student.getProgram());
            semesterField.setText(String.valueOf(student.getSemester()));
        }
    }

    @FXML
    private void saveProfile() {
        Student student = Session.getCurrentStudent();
        if (student != null) {
            student.setName(nameField.getText());
            student.setEmail(emailField.getText());
            student.setProgram(programField.getText());
            try {
                student.setSemester(Integer.parseInt(semesterField.getText()));
            } catch (NumberFormatException e) {
            }
            StudentDataIO.saveStudent(student);
        }
    }

    @FXML
    private void goBack() throws Exception {
        Stage stage = (Stage) profilePane.getScene().getWindow();

        // Correct resource path for your setup
        URL fxmlLocation = getClass().getResource("/dashboard-view.fxml");
        System.out.println("FXML URL: " + fxmlLocation);  // Debug: prints the URL or null

        if (fxmlLocation == null) {
            throw new RuntimeException("dashboard-view.fxml not found!");
        }

        FXMLLoader loader = new FXMLLoader(fxmlLocation);
        Scene scene = new Scene(loader.load());
        stage.setScene(scene);
    }

}