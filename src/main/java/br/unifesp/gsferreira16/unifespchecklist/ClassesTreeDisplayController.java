package br.unifesp.gsferreira16.unifespchecklist;

import br.unifesp.gsferreira16.classmenumanager.ClassMenu;
import br.unifesp.gsferreira16.classmenumanager.ClassMenuManager;
import br.unifesp.gsferreira16.studentinformation.StudentCourseStatus;
import br.unifesp.gsferreira16.studentinformation.StudentFacade;
import br.unifesp.gsferreira16.studentinformation.StudentHistoryInterface;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.net.URL;
import java.util.Map;
import java.util.ResourceBundle;

public class ClassesTreeDisplayController implements Initializable {

    @FXML
    private HBox hBoxRoot;

    @FXML
    private AnchorPane rootPane;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }

    private void addCheckCardsToVBox(Map<String, StudentCourseStatus> coursesMap, VBox vBox, String keyCode) throws IOException {
        ClassMenu classMenu = ClassMenuManager.getClassMenu(keyCode);
        FXMLLoader loader = new FXMLLoader(getClass().getResource("class-check-card.fxml"));
        AnchorPane classCheckCard = loader.load();
        ClassCheckCardController controller = loader.getController();
        controller.reload(keyCode, coursesMap.get(keyCode));
        vBox.getChildren().add(classCheckCard);
        if (classMenu == null) return;
        for (String key: classMenu.getPreReqs()) {
            addCheckCardsToVBox(coursesMap, vBox, key);
        }
    }

    private void buildAllCheckCards() {
        StudentHistoryInterface studentHistory = StudentFacade.getCurrentUserHistory();
        Map<String, StudentCourseStatus> coursesMap = studentHistory.getCompletionStatus();
        hBoxRoot.getChildren().setAll();
        try {
            for (String key : coursesMap.keySet()) {
                VBox vBox = new VBox();
                addCheckCardsToVBox(coursesMap, vBox, key);
                hBoxRoot.getChildren().add(vBox);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void reload() {
        buildAllCheckCards();
    }
}
