package br.unifesp.gsferreira16.unifespchecklist;

import br.unifesp.gsferreira16.classmenumanager.ClassMenuExtractor;
import br.unifesp.gsferreira16.classmenumanager.ClassMenuManager;
import br.unifesp.gsferreira16.programconfig.ProgramConfig;
import br.unifesp.gsferreira16.programconfig.ProgramFacade;
import com.jfoenix.controls.JFXButton;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextArea;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.net.URL;
import java.nio.file.FileSystems;
import java.util.ResourceBundle;

public class ImportClassMenuController implements Initializable {

    @FXML
    private JFXButton exportDataTabButton;

    @FXML
    private JFXButton importDataTabButton;

    @FXML
    private JFXButton importMultiButton;

    @FXML
    private JFXButton importSingleButton;

    @FXML
    private JFXButton importTabButton;

    @FXML
    private Label titleLabel;

    @FXML
    private ProgressBar importAllProgressBar;

    private FileChooser fileChooser;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        fileChooser = new FileChooser();
        fileChooser.setInitialDirectory(FileSystems.getDefault().getPath("res").toFile());
    }

    private void adjustFont() {
        exportDataTabButton.setFont(ProgramFacade.getTextFont());
        importDataTabButton.setFont(ProgramFacade.getTextFont());
        importMultiButton.setFont(ProgramFacade.getTextFont());
        importSingleButton.setFont(ProgramFacade.getTextFont());
        importTabButton.setFont(ProgramFacade.getTextFont());
        titleLabel.setFont(ProgramFacade.getTitleFont());
    }

    private void importClassMenu(File file) {
        ClassMenuExtractor classMenuExtractor = new ClassMenuExtractor(importAllProgressBar);
        classMenuExtractor.getClassMenu(file);
    }

    private void importClassMenusFromFolder() {
        ClassMenuExtractor classMenuExtractor = new ClassMenuExtractor(importAllProgressBar);
        Thread thread = new Thread(classMenuExtractor);
        thread.setDaemon(true);
        thread.start();
    }

    @FXML
    private void importButton(ActionEvent event) {
        File file = fileChooser.showOpenDialog(new Stage());
        importClassMenu(file);
    }

    @FXML
    private void importAllButton(ActionEvent event) {
        importClassMenusFromFolder();
    }

    public void reload() {
        adjustFont();
    }
}
