package br.unifesp.gsferreira16.unifespchecklist;

import br.unifesp.gsferreira16.programconfig.ProgramFacade;
import br.unifesp.gsferreira16.studentinformation.StudentFacade;
import com.jfoenix.controls.JFXButton;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextArea;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.FileSystems;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.ResourceBundle;

public class InsertionController implements Initializable {

    private FileChooser fileChooser;

    @FXML
    private JFXButton autoInsertHistButton;

    @FXML
    private JFXButton loadFileButton;

    @FXML
    private JFXButton manualInsertCertButton;

    @FXML
    private JFXButton manualInsertHistButton;

    private List<JFXButton> coloredButtons;

    @FXML
    private Label titleLabel;

    @FXML
    private Pane screenPane;

    @FXML
    private Label alertLabel;

    @FXML
    private CheckBox professorModeCheckBox;

    @FXML
    private AnchorPane rootAnchorPane;

    @FXML
    private AnchorPane historyAutomatic;

    private AnchorPane certificateManual = null;
    private ComplementaryHoursInsertionController complementaryHoursInsertionController;

    private BorderPane courseAdderManual = null;
    private AddStudentCoursesController addStudentCoursesController;

    private boolean selected = true;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        coloredButtons = new ArrayList<>();
        coloredButtons.add(autoInsertHistButton);
        coloredButtons.add(manualInsertHistButton);
        coloredButtons.add(manualInsertCertButton);

        fileChooser = new FileChooser();
        fileChooser.setInitialDirectory(FileSystems.getDefault().getPath("res").toFile());
    }

    private void recolorButtons(int selectedPage) {
        for (int i = 0; i < coloredButtons.size(); i++) {
            JFXButton button = coloredButtons.get(i);
            button.getStyleClass().remove("submenu-chosen");
            button.getStyleClass().remove("submenu-not-chosen");
            if (i == selectedPage) {
                //System.out.println(i);
                button.getStyleClass().add("submenu-chosen");
            }
            else {
                button.getStyleClass().add("submenu-not-chosen");
            }
        }
    }

    private void adjustFont() {
        autoInsertHistButton.setFont(ProgramFacade.getTextFont());
        loadFileButton.setFont(ProgramFacade.getTextFont());
        manualInsertCertButton.setFont(ProgramFacade.getTextFont());
        manualInsertHistButton.setFont(ProgramFacade.getTextFont());
        titleLabel.setFont(ProgramFacade.getTitleFont());
        professorModeCheckBox.setFont(ProgramFacade.getTextFont());
        alertLabel.setFont(ProgramFacade.getTextFont());
    }

    @FXML
    private void changeHistoryExtractor(ActionEvent event) {
        selected = professorModeCheckBox.isSelected();
        if (selected) {
            professorModeCheckBox.setText("Modo Professor");
        }
        else {
            professorModeCheckBox.setText("Modo Aluno");
        }
        ProgramFacade.setHistExtractor(selected);
    }

    @FXML
    public void loadFile(ActionEvent event) {
        File file = fileChooser.showOpenDialog(new Stage());
        String fileString = "";
        try {
            PDDocument readDoc = Loader.loadPDF(file);
            PDFTextStripper docStripper = new PDFTextStripper();
            fileString = docStripper.getText(readDoc);
            StudentFacade.extractCoursesFromText(fileString);
            alertLabel.setText("Upload concluído!");
            alertLabel.setTextFill(Color.GREEN);
            readDoc.close();
        } catch (Exception e) {
            alertLabel.setText("Upload não concluído!");
            alertLabel.setTextFill(Color.RED);
        }
    }

    @FXML
    public void loadAutomaticHistoryInsertion(ActionEvent event) {
        screenPane.getChildren().setAll(historyAutomatic);
        recolorButtons(0);
    }

    @FXML
    public void loadManualCertificateInsertion(ActionEvent event) {
        recolorButtons(2);
        if (certificateManual != null) {
            screenPane.getChildren().setAll(certificateManual);
            return;
        }
        try {
            FXMLLoader loader = new FXMLLoader(Objects.requireNonNull(getClass().getResource("complementary-hours-insert.fxml")));
            certificateManual = loader.load();
            certificateManual.prefWidthProperty().bind(screenPane.widthProperty());
            certificateManual.prefHeightProperty().bind(screenPane.heightProperty());
            complementaryHoursInsertionController = loader.getController();
            complementaryHoursInsertionController.reload();
            screenPane.getChildren().setAll(certificateManual);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void loadManualCourseInsertion(ActionEvent event) {
        recolorButtons(1);
        if (courseAdderManual != null) {
            screenPane.getChildren().setAll(courseAdderManual);
            return;
        }
        try {
            FXMLLoader loader = new FXMLLoader(Objects.requireNonNull(getClass().getResource("add-student-courses.fxml")));
            courseAdderManual = loader.load();
            addStudentCoursesController = loader.getController();
            addStudentCoursesController.reload();
            screenPane.getChildren().setAll(courseAdderManual);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void reload() {
        adjustFont();
        alertLabel.setText("");
        if (complementaryHoursInsertionController != null) complementaryHoursInsertionController.reload();
        if (addStudentCoursesController != null) addStudentCoursesController.reload();
    }

}
