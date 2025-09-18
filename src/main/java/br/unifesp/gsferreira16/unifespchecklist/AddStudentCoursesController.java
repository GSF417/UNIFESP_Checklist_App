package br.unifesp.gsferreira16.unifespchecklist;

import br.unifesp.gsferreira16.programconfig.ProgramFacade;
import br.unifesp.gsferreira16.studentinformation.StudentCourse;
import br.unifesp.gsferreira16.studentinformation.StudentFacade;
import br.unifesp.gsferreira16.studentinformation.StudentHistory;
import br.unifesp.gsferreira16.studentinformation.StudentHistoryInterface;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;

import com.jfoenix.controls.JFXButton;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.text.Font;

import java.net.URL;
import java.util.ResourceBundle;

public class AddStudentCoursesController implements Initializable {

    private final String[] statusChoiceBoxItems = {
        "APROVADO",
        "CUMPRIDO",
        "EM CURSO",
        "NÃO CUMPRIDO",
        "REPROVADO",
        "REPROV./FREQ"
    };

    @FXML
    private Label codeLabel;

    @FXML
    private Label nameLabel;

    @FXML
    private Label statusLabel;

    @FXML
    private Label titleLabel;

    @FXML
    private Label choiceAlertLabel;

    @FXML
    private Label codeAlertLabel;

    @FXML
    private TextField codeTextField;

    @FXML
    private Label nameAlertLabel;

    @FXML
    private TextField nameTextField;

    @FXML
    private ChoiceBox<String> statusChoiceBox;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        statusChoiceBox.getItems().addAll(statusChoiceBoxItems);
    }

    private void adjustFont() {
        codeLabel.setFont(ProgramFacade.getTextFont());
        nameLabel.setFont(ProgramFacade.getTextFont());
        titleLabel.setFont(ProgramFacade.getTextFont());
        statusLabel.setFont(ProgramFacade.getTextFont());
    }

    public void reload() {
        adjustFont();
    }

    private void showNameAlert() {
        nameAlertLabel.setText("Por favor, insira o nome da UC");
    }

    private void hideNameAlert() {
        nameAlertLabel.setText("");
    }

    private void showCodeAlert() {
        codeAlertLabel.setText("Por favor, insira o código da UC");
    }

    private void hideCodeAlert() {
        codeAlertLabel.setText("");
    }

    private void showStatusAlert() {
        codeAlertLabel.setText("Por favor, insira o status da UC");
    }

    private void hideStatusAlert() {
        codeAlertLabel.setText("");
    }

    @FXML
    private void addCourseToHistory(ActionEvent event) {
        hideNameAlert();
        hideCodeAlert();
        hideStatusAlert();
        String name = nameTextField.getText();
        if (name.isEmpty()) {
            showNameAlert();
            return;
        }
        hideNameAlert();
        String code = codeTextField.getText();
        if (code.isEmpty()) {
            showCodeAlert();
            return;
        }
        hideCodeAlert();
        String status = statusChoiceBox.getValue();
        if (status.isEmpty()) {
            showStatusAlert();
            return;
        }
        hideStatusAlert();
        StudentHistoryInterface studentHistory = StudentFacade.getCurrentUserHistory();
        studentHistory.addCourse(code, new StudentCourse(name, status, code));
    }

}
