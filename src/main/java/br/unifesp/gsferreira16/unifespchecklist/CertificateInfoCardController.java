package br.unifesp.gsferreira16.unifespchecklist;

import br.unifesp.gsferreira16.programconfig.ProgramFacade;
import br.unifesp.gsferreira16.studentinformation.StudentCertificateI;
import br.unifesp.gsferreira16.studentinformation.StudentFacade;
import com.jfoenix.controls.JFXButton;
import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.text.Font;

import java.net.URL;
import java.util.ResourceBundle;

public class CertificateInfoCardController implements Initializable {

    @FXML
    private HBox classInfoHBox;

    @FXML
    private Label nameLabel;

    @FXML
    private Label timeLabel;

    @FXML
    private Label semesterLabel;

    @FXML
    private Label typeLabel;

    @FXML
    private JFXButton removeButton;

    private String certificateName;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }

    private void adjustFont() {
        nameLabel.setFont(ProgramFacade.getTextFont());
        timeLabel.setFont(ProgramFacade.getTextFont());
        typeLabel.setFont(ProgramFacade.getTextFont());
        semesterLabel.setFont(ProgramFacade.getTextFont());
        removeButton.setFont(ProgramFacade.getTextFont());
    }

    @FXML
    private void removeThisCertificate(ActionEvent event) {
        StudentFacade.removeCertificateFromCurrentUser(certificateName);
    }

    public void reload(StudentCertificateI certificate) {
        certificateName = certificate.getName();
        nameLabel.setText("Nome: "+certificate.getName());
        timeLabel.setText("Carga Horária: "+certificate.getHourCount());
        semesterLabel.setText("Termo: "+certificate.getSemester());
        typeLabel.setText("Eixo: "+certificate.getType());
        adjustFont();
    }
}
