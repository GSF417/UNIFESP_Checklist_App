package br.unifesp.gsferreira16.unifespchecklist;

import br.unifesp.gsferreira16.classmenumanager.ClassMenu;
import br.unifesp.gsferreira16.classmenumanager.ClassMenuManager;
import br.unifesp.gsferreira16.programconfig.ProgramFacade;
import br.unifesp.gsferreira16.studentinformation.StudentCourseStatus;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

import java.net.URL;
import java.util.ResourceBundle;

public class ClassCheckCardController implements Initializable {

    @FXML
    private Label codeLabel;

    @FXML
    private Label extensionTimeLabel;

    @FXML
    private Label nameLabel;

    @FXML
    private Label practiceTimeLabel;

    @FXML
    private Label theoryTimeLabel;

    @FXML
    private Label totalTimeLabel;

    @FXML
    private VBox vBoxRoot;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }

    private void adjustFont() {
        nameLabel.setFont(ProgramFacade.getTitleFont());
        codeLabel.setFont(ProgramFacade.getTextFont());
        totalTimeLabel.setFont(ProgramFacade.getTextFont());
        theoryTimeLabel.setFont(ProgramFacade.getTextFont());
        practiceTimeLabel.setFont(ProgramFacade.getTextFont());
        extensionTimeLabel.setFont(ProgramFacade.getTextFont());
    }

    public void reload(String code, StudentCourseStatus status) {
        ClassMenu classMenu = ClassMenuManager.getClassMenu(code);
        adjustFont();
        if (classMenu == null) {
            nameLabel.setText("[Não encontrado!]");
            codeLabel.setText(code);
            totalTimeLabel.setText("Carga Horária Total: -");
            theoryTimeLabel.setText("Carga Horária Teórica: -");
            practiceTimeLabel.setText("Carga Horária Prática: -");
            extensionTimeLabel.setText("Carga Horária Extensionista: -");
            return;
        }
        nameLabel.setText(classMenu.getName());
        codeLabel.setText(code);
        totalTimeLabel.setText("Carga Horária Total: "+classMenu.getTotalTime());
        theoryTimeLabel.setText("Carga Horária Teórica: "+classMenu.getTheoryTime());
        practiceTimeLabel.setText("Carga Horária Prática: "+classMenu.getPracticalTime());
        extensionTimeLabel.setText("Carga Horária Extensionista: "+classMenu.getExtensionTime());
        if (status == null) {
            status = StudentCourseStatus.MISSING;
        }
        switch (status) {
            case COMPLETED:
                vBoxRoot.getStyleClass().clear();
                vBoxRoot.getStyleClass().add("approved");
                break;
            case MISSING:
                vBoxRoot.getStyleClass().clear();
                vBoxRoot.getStyleClass().add("missing");
                break;
            case READY:
                vBoxRoot.getStyleClass().clear();
                vBoxRoot.getStyleClass().add("ready");
                break;
        }
    }
}
