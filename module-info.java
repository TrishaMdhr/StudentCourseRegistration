module iims.com.studentassignment {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.fasterxml.jackson.databind;

    exports student;
    exports student.controller;
    exports student.model;
    exports student.util;

    opens student to javafx.graphics;
    opens student.controller to javafx.fxml;
    opens student.model to com.fasterxml.jackson.databind;
    opens student.util to com.fasterxml.jackson.databind;
}
