package student.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.util.Callback;
import student.Session;
import student.model.Student;

import java.io.IOException;

public class ViewCoursesController {

    @FXML
    private TableView<CourseEntry> registeredCoursesTable;

    @FXML
    private TableColumn<CourseEntry, String> courseNameColumn;

    @FXML
    private TableColumn<CourseEntry, Void> actionColumn;

    private ObservableList<CourseEntry> coursesData;

    @FXML
    private void initialize() {
        Student student = Session.getCurrentStudent();

        courseNameColumn.setCellValueFactory(new PropertyValueFactory<>("courseName"));

        coursesData = FXCollections.observableArrayList();

        if (student != null) {
            for (String course : student.getRegisteredCourses()) {
                coursesData.add(new CourseEntry(course));
            }
        }

        registeredCoursesTable.setItems(coursesData);

        addDeleteButtonToTable();
    }

    private void addDeleteButtonToTable() {
        Callback<TableColumn<CourseEntry, Void>, TableCell<CourseEntry, Void>> cellFactory = new Callback<>() {
            @Override
            public TableCell<CourseEntry, Void> call(final TableColumn<CourseEntry, Void> param) {
                return new TableCell<>() {

                    private final Button btn = new Button("Delete");

                    {
                        btn.setOnAction(event -> {
                            CourseEntry courseEntry = getTableView().getItems().get(getIndex());
                            removeCourse(courseEntry);
                        });
                    }

                    @Override
                    public void updateItem(Void item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty) {
                            setGraphic(null);
                        } else {
                            setGraphic(btn);
                        }
                    }
                };
            }
        };

        actionColumn.setCellFactory(cellFactory);
    }

    private void removeCourse(CourseEntry courseEntry) {
        Student student = Session.getCurrentStudent();
        if (student != null) {
            // Remove from the student's registered courses
            student.getRegisteredCourses().remove(courseEntry.getCourseName());
            // Remove from the observable list to update the UI
            coursesData.remove(courseEntry);
        }
    }

    @FXML
    private void goBack() throws IOException {
        Stage stage = (Stage) registeredCoursesTable.getScene().getWindow();

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/dashboard-view.fxml"));

        Scene scene = new Scene(loader.load());
        stage.setScene(scene);
        stage.show();
    }

    public static class CourseEntry {
        private final String courseName;

        public CourseEntry(String courseName) {
            this.courseName = courseName;
        }

        public String getCourseName() {
            return courseName;
        }
    }
}