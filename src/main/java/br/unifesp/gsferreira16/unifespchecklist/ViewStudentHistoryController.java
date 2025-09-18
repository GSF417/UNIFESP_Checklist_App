package br.unifesp.gsferreira16.unifespchecklist;

import br.unifesp.gsferreira16.programconfig.ProgramFacade;
import br.unifesp.gsferreira16.studentinformation.StudentCourseI;
import br.unifesp.gsferreira16.studentinformation.StudentHistoryInterface;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.net.URL;
import java.util.Map;
import java.util.ResourceBundle;

public class ViewStudentHistoryController implements Initializable {

    @FXML
    private VBox displayClassesVBox;

    @FXML
    private Label titleLabel;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }

    public void reload(StudentHistoryInterface studentHistory) {
        titleLabel.setFont(ProgramFacade.getTitleFont());
        if (studentHistory == null) return;
        Map<String, StudentCourseI> coursesMap = studentHistory.getCoursesMap();
        displayClassesVBox.getChildren().setAll();
        for (String code: coursesMap.keySet()) {
            StudentCourseI studentCourse = studentHistory.getCourse(code);
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("class-info-card.fxml"));
                HBox classInfoCard = loader.load();
                ClassInfoCardController controller = loader.getController();
                displayClassesVBox.getChildren().add(classInfoCard);
                controller.reload(studentCourse, code);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
