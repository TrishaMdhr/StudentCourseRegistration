package student.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import student.Session;
import student.model.Student;
import student.util.StudentDataIO;

import java.util.List;

public class LoginController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;

    @FXML
    private void login(ActionEvent event) throws Exception {
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();
        if (username.equals("admin") && password.equals("12345")) {
            errorLabel.setText("");

            List<Student> allStudents = StudentDataIO.loadStudents();
            Student foundStudent = null;

            for (Student s : allStudents) {
                if (s.getEmail().equalsIgnoreCase("trisha@example.com")) {
                    foundStudent = s;
                    break;
                }
            }

            if (foundStudent == null) {
                foundStudent = new Student("Trisha Manandhar", "trisha@example.com", "Computer Science", 6);
                foundStudent.getRegisteredCourses().add("Java Programming");
                allStudents.add(foundStudent);
                StudentDataIO.saveAllStudents(allStudents);
            }

            Session.setCurrentStudent(foundStudent);

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/dashboard-view.fxml"));
            Stage stage = (Stage) usernameField.getScene().getWindow();
            stage.setScene(new Scene(loader.load()));
            stage.show();

        } else {
            errorLabel.setText("Incorrect username or password");
        }
    }

    @FXML
    private void exitApplication() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to exit?", ButtonType.YES, ButtonType.NO);
        alert.setTitle("Exit Confirmation");
        alert.setHeaderText(null);
        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.YES) {
                System.exit(0);
            }
        });
    }
}
