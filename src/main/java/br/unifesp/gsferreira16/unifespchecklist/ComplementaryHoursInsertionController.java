package br.unifesp.gsferreira16.unifespchecklist;

import br.unifesp.gsferreira16.gradcoursemanager.GradCourse;
import br.unifesp.gsferreira16.gradcoursemanager.GradCourseManager;
import br.unifesp.gsferreira16.programconfig.ProgramFacade;
import br.unifesp.gsferreira16.studentinformation.StudentCertificate;
import br.unifesp.gsferreira16.studentinformation.StudentFacade;
import br.unifesp.gsferreira16.studentinformation.StudentHistory;
import br.unifesp.gsferreira16.studentinformation.StudentHistoryInterface;
import com.jfoenix.controls.JFXButton;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.net.URL;
import java.util.*;

public class ComplementaryHoursInsertionController implements Initializable {

    private final String[] typeItems = {
            "I",
            "II",
            "III",
            "IV",
            "V",
            "VI",
            "VII"
    };

    private final Map<String, String> typesAndDefs = new TreeMap<String, String>();

    @FXML
    private AnchorPane rootPane;

    @FXML
    private Label certNameLabel;

    @FXML
    private Label hoursInsertLabel;

    @FXML
    private JFXButton insertButton;

    @FXML
    private Label titleLabel;

    @FXML
    private Label typesChoiceBoxLabel;

    @FXML
    private Label typesListLabel;

    @FXML
    private TextField certificateNameField;

    @FXML
    private TextField certificateHoursField;

    @FXML
    private Label hoursAlertLabel;

    @FXML
    private Label typeAlertLabel;

    @FXML
    private Label userAlertLabel;

    @FXML
    private ChoiceBox<String> certificateTypeBox;

    @FXML
    private VBox typesVBox;

    @FXML
    private Label semesterAlertLabel;

    @FXML
    private Label semesterInsertLabel;

    @FXML
    private TextField semestersField;

    @FXML
    private ScrollPane vBoxScrollPane;

    @FXML
    private HBox hBoxRootPane;

    private void updateLabels() {
        StudentHistoryInterface studentHistory = StudentFacade.getCurrentUserHistory();
        GradCourse compEng = GradCourseManager.compEngCourse;
        Map<String, Integer> certificatesMap = studentHistory.getCertificateHoursMap(compEng.getCompHours());
        typesVBox.getChildren().setAll();
        List<HBox> hBoxes = new ArrayList<HBox>();
        typesAndDefs.forEach((key, value) -> {
            HBox hBox = new HBox();
            hBox.setSpacing(20);
            Label label = new Label(key+". "+value);
            label.setPrefWidth(150);
            label.setMaxWidth(150);
            label.wrapTextProperty().set(true);
            hBox.getChildren().add(label);
            int certificateHours = certificatesMap.getOrDefault(key, 0);
            int hoursLimit = compEng.getCompHoursLimit(key);
            label = new Label(certificateHours+"/"+hoursLimit);
            if (certificateHours >= hoursLimit) label.setTextFill(Color.RED);
            hBox.getChildren().add(label);
            hBoxes.add(hBox);
        });
        typesVBox.getChildren().addAll(hBoxes);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        typesAndDefs.put("EC-I", "Projetos de Iniciação Científica ou Tecnológica");
        typesAndDefs.put("EC-II", "Monitoria");
        typesAndDefs.put("EC-III", "Palestra, oficina, minicursos on-line ou presencial, maratona, hands-on (como ouvinte)");
        typesAndDefs.put("EC-IV", "Organização de eventos científicos e tecnológicos, ou apresentação de trabalhos/estudos/minicursos em simpósios, conferências, congressos, feiras e workshops");
        typesAndDefs.put("EC-V", "Projetos de Extensão");
        typesAndDefs.put("EC-VI", "Órgão colegiado ou presidência do centro acadêmico");
        typesAndDefs.put("EC-VII", "Participação como representante discente na CCEC.");
        certificateTypeBox.getItems().addAll(typesAndDefs.keySet());
        updateLabels();
    }

    private void adjustFont() {
        certNameLabel.setFont(ProgramFacade.getTextFont());
        hoursInsertLabel.setFont(ProgramFacade.getTextFont());
        insertButton.setFont(ProgramFacade.getTextFont());
        typesChoiceBoxLabel.setFont(ProgramFacade.getTextFont());
        typesListLabel.setFont(ProgramFacade.getTextFont());
        titleLabel.setFont(ProgramFacade.getTitleFont());
        semesterInsertLabel.setFont(ProgramFacade.getTextFont());
    }

    private void showHoursAlert() {
        hoursAlertLabel.setText("Por favor, insira um número inteiro no campo de horas");
    }

    private void hideHoursAlert() {
        hoursAlertLabel.setText("");
    }

    private void showTypeAlert() {
        typeAlertLabel.setText("Por favor, escolha um eixo");
    }

    private void hideTypeAlert() {
        typeAlertLabel.setText("");
    }

    private void showUserAlert() {
        userAlertLabel.setText("Usuário não existe. Por favor insira seu histórico na página de inserção automática.");
        userAlertLabel.setTextFill(Color.RED);
    }

    private void showSuccessfulInsertion() {
        userAlertLabel.setText("Certificado inserido com sucesso!");
        userAlertLabel.setTextFill(Color.GREEN);
    }

    private void showSemesterAlert() {
        semesterAlertLabel.setText("Por favor, insira um número valido para o termo do certificado no campo respectivo");
    }

    private void hideSemesterAlert() {
        semesterAlertLabel.setText("");
    }

    private void hideUserAlert() {
        userAlertLabel.setText("");
    }

    @FXML
    private void insertComplementaryHours(ActionEvent actionEvent) {
        String name = certificateNameField.getText();
        hideUserAlert();
        hideTypeAlert();
        hideHoursAlert();
        int hours = 0;
        try {
            hours = Integer.parseInt(certificateHoursField.getText());
        }
        catch (NumberFormatException e) {
            showHoursAlert();
            return;
        }
        hideHoursAlert();
        int semester = 0;
        try {
            semester = Integer.parseInt(semestersField.getText());
        }
        catch (NumberFormatException e) {
            showSemesterAlert();
            return;
        }
        hideSemesterAlert();
        String type = certificateTypeBox.getValue();
        if (type == null) {
            showTypeAlert();
            return;
        }
        hideTypeAlert();
        StudentCertificate certificate = new StudentCertificate(name, type, hours, semester);
        if (!StudentFacade.addCertificateToCurrentUser(certificate)) {
            showUserAlert();
            return;
        }
        showSuccessfulInsertion();
        updateLabels();
    }

    public void reload() {
        adjustFont();
        updateLabels();
    }

}
