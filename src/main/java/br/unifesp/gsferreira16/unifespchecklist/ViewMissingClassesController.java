package br.unifesp.gsferreira16.unifespchecklist;

import br.unifesp.gsferreira16.gradcoursemanager.GradCourse;
import br.unifesp.gsferreira16.programconfig.ProgramFacade;
import br.unifesp.gsferreira16.studentinformation.*;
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

public class ViewMissingClassesController implements Initializable {

    @FXML
    private VBox displayClassesVBox;

    @FXML
    private Label titleLabel;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }

    public void reload(StudentHistoryInterface studentHistory, GradCourse gradCourse) {
        titleLabel.setFont(ProgramFacade.getTitleFont());
        if (studentHistory == null) return;
        if (gradCourse == null) return;
        studentHistory.setupCompletionStatus(gradCourse);
        Map<String, StudentCourseStatus> completionStatus = studentHistory.getCompletionStatus();
        displayClassesVBox.getChildren().setAll();
        for (String code: completionStatus.keySet()) {
            if (completionStatus.get(code).equals(StudentCourseStatus.COMPLETED)) continue;
            StudentCourseI studentCourse = studentHistory.getCoursesMap().get(code);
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
