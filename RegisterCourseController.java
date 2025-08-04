package student.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import student.Session;
import student.model.Student;
import student.util.StudentDataIO;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class RegisterCourseController {

    @FXML
    private VBox coursesContainer;

    @FXML
    private Button registerButton;

    private final List<String> allCourses = List.of(
            "Java Programming", "Database Systems", "Data Structures",
            "Operating Systems", "Computer Networks", "Software Engineering"
    );

    private final List<CheckBox> courseCheckBoxes = new ArrayList<>();

    @FXML
    private void initialize() {
        Student student = Session.getCurrentStudent();

        for (String course : allCourses) {
            CheckBox cb = new CheckBox(course);
            if (student != null && student.getRegisteredCourses().contains(course)) {
                cb.setSelected(true);
            }
            courseCheckBoxes.add(cb);
            coursesContainer.getChildren().add(cb);
        }
    }

    @FXML
    private void registerCourses() {
        Student student = Session.getCurrentStudent();
        if (student != null) {
            List<String> selectedCourses = new ArrayList<>();
            for (CheckBox cb : courseCheckBoxes) {
                if (cb.isSelected()) {
                    selectedCourses.add(cb.getText());
                }
            }
            student.getRegisteredCourses().clear();
            student.getRegisteredCourses().addAll(selectedCourses);

            StudentDataIO.saveStudent(student);

            System.out.println("Courses registered: " + selectedCourses);
        }
    }

    @FXML
    private void goBack() {
        try {
            Stage stage = (Stage) coursesContainer.getScene().getWindow();

            URL fxmlLocation = getClass().getResource("/dashboard-view.fxml");
            System.out.println("FXML URL: " + fxmlLocation);

            if (fxmlLocation == null) {
                throw new RuntimeException("Cannot find dashboard-view.fxml! Check the path.");
            }

            FXMLLoader loader = new FXMLLoader(fxmlLocation);
            Parent root = loader.load();

            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}