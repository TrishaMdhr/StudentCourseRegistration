package student.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.stage.Stage;
import student.util.StudentDataIO;
import student.model.Student;

import java.io.IOException;
import java.util.List;

public class ChartController {

    @FXML
    private BarChart<String, Number> courseBarChart;

    @FXML
    private void initialize() {
        List<Student> students = StudentDataIO.loadStudents(); // Load from student_data.json
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Courses Registered");

        for (Student student : students) {
            int count = student.getRegisteredCourses().size();
            series.getData().add(new XYChart.Data<>(student.getName(), count));
        }

        courseBarChart.getData().add(series);
    }

    @FXML
    private void goBack() throws IOException {
        Stage stage = (Stage) courseBarChart.getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/dashboard-view.fxml"));
        Scene scene = new Scene(loader.load());
        stage.setScene(scene);
    }
}
