package br.unifesp.gsferreira16.unifespchecklist;

import br.unifesp.gsferreira16.studentinformation.StudentCertificate;
import br.unifesp.gsferreira16.studentinformation.StudentCertificateI;
import br.unifesp.gsferreira16.studentinformation.StudentFacade;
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

public class DisplayCertificatesController implements Initializable {

    @FXML
    private VBox displayCertificatesVBox;

    private void displayAllCertificates() {
        Map<String, StudentCertificateI> certificateMap = StudentFacade.getCertificateMapFromCurrentUser();
        displayCertificatesVBox.getChildren().setAll();
        for (StudentCertificateI certificate: certificateMap.values()) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("certificate-info-card.fxml"));
                HBox classInfoCard = loader.load();
                CertificateInfoCardController controller = loader.getController();
                displayCertificatesVBox.getChildren().add(classInfoCard);
                controller.reload(certificate);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            //displayCertificatesVBox.getChildren().add(new Label("\""+certificate.getName()+"\", Eixo: "+certificate.getType()+", Horas: "+certificate.getHourCount()));
        }
    }

    @Override
    @FXML
    public void initialize(URL url, ResourceBundle resourceBundle) {
        StudentFacade.setDisplayCertificatesController(this);
    }

    public void reload() {
        displayAllCertificates();
    }

}
