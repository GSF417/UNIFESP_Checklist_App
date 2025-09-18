package br.unifesp.gsferreira16.unifespchecklist;

import br.unifesp.gsferreira16.classmenumanager.ClassMenu;
import br.unifesp.gsferreira16.classmenumanager.ClassMenuManager;
import br.unifesp.gsferreira16.programconfig.ProgramFacade;
import br.unifesp.gsferreira16.studentinformation.StudentCourseI;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

import java.net.URL;
import java.util.ResourceBundle;

public class ClassInfoCardController implements Initializable {

    @FXML
    private HBox classInfoHBox;

    @FXML
    private Label codeLabel;

    @FXML
    private Label extensionTimeLabel;

    @FXML
    private Label nameLabel;

    @FXML
    private Label prereqsLabel;

    @FXML
    private Label totalTimeLabel;

    @FXML
    private Label statusLabel;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }

    private void adjustFont() {
        codeLabel.setFont(ProgramFacade.getTextFont());
        extensionTimeLabel.setFont(ProgramFacade.getTextFont());
        nameLabel.setFont(ProgramFacade.getTitleFont());
        prereqsLabel.setFont(ProgramFacade.getTextFont());
        totalTimeLabel.setFont(ProgramFacade.getTextFont());
        statusLabel.setFont(ProgramFacade.getTextFont());
    }

    public void reload(StudentCourseI studentCourse, String code) {
        ClassMenu classMenu = ClassMenuManager.getClassMenu(code);
        adjustFont();
        if (classMenu == null) {
            codeLabel.setText("Código: "+code+" [UC não encontrada!]");
            extensionTimeLabel.setText("Carga horária extensionista: -");
            nameLabel.setText("Nome: "+studentCourse.getName());
            prereqsLabel.setText("Pré-requisitos: -");
            totalTimeLabel.setText("Carga horária total: -");
            statusLabel.setText("Status: "+studentCourse.getStatus());
            return;
        };
        codeLabel.setText("Código: " + code);
        extensionTimeLabel.setText("Carga horária extensionista: "+classMenu.getExtensionTime());
        nameLabel.setText("Nome: "+classMenu.getName());
        prereqsLabel.setText("Pré-requisitos: "+classMenu.preReqsToString());
        totalTimeLabel.setText("Carga horária total: "+classMenu.getTotalTime());
        if (studentCourse == null) return;
        statusLabel.setText("Status: "+studentCourse.getStatus());
    }
}
