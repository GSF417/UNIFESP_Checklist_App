package br.unifesp.gsferreira16.unifespchecklist;

import br.unifesp.gsferreira16.gradcoursemanager.GradCourse;
import br.unifesp.gsferreira16.gradcoursemanager.GradCourseManager;
import br.unifesp.gsferreira16.programconfig.ProgramFacade;
import br.unifesp.gsferreira16.reportwriter.PDFReportWriter;
import br.unifesp.gsferreira16.reportwriter.ReportWriter;
import br.unifesp.gsferreira16.studentinformation.StudentFacade;
import br.unifesp.gsferreira16.studentinformation.StudentHistoryInterface;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import com.jfoenix.controls.JFXButton;

import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Paths;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class ProgressVisualizeController implements Initializable {

    @FXML
    private JFXButton mainButton, historyButton, missingButton, certificatesButton, treesButton, reportGenerateButton, removeHistoryButton;

    private List<JFXButton> coloredButtons;

    @FXML
    private Label titleTextLabel;

    @FXML
    private Label totalHoursTextLabel, totalHoursLabel, totalHoursPercentage;

    @FXML
    private ProgressBar totalHoursBar;

    @FXML
    private Label extensionHoursTextLabel, extensionHoursLabel, extensionHoursPercentage;
    @FXML
    private ProgressBar extensionHoursBar;

    @FXML
    private Label compHoursTextLabel, compHoursLabel, compHoursPercentage;
    @FXML
    private ProgressBar compHoursBar;

    @FXML
    private Label completionLabel;

    @FXML
    private Pane rootPane;

    @FXML
    private AnchorPane courseProgressAnchorPane;

    private AnchorPane certificateView;
    private AnchorPane studentHistoryView;
    private AnchorPane missingClassesView;
    private AnchorPane displayCoursesTree;
    private DisplayCertificatesController displayCertificatesController;
    private ViewMissingClassesController viewMissingClassesController;
    private ViewStudentHistoryController viewStudentHistoryController;
    private ClassesTreeDisplayController classesTreeDisplayController;

    private void loadHistoryInformation() {
        int semestersUntilCompletion;
        StudentHistoryInterface history = StudentFacade.getCurrentUserHistory();
        DecimalFormat decimalFormat = new DecimalFormat("#.##");
        GradCourse compEng = GradCourseManager.compEngCourse;
        if (history == null) return;
        int totalHours = history.compareCompletedTotalHours(compEng);
        int totalHoursReq = compEng.getTotalHoursReq();
        double totalHoursPercent = Math.min(100, (double) totalHours/totalHoursReq * 100);
        int extensionHours = history.compareExtensionHours(compEng);
        int extensionHoursReq = compEng.getExtHoursRequirement();
        double extensionHoursPercent = Math.min(100, (double) extensionHours/extensionHoursReq * 100);
        int compHours = history.compareComplementaryHours(compEng);
        int compHoursReq = compEng.getCompHoursRequirement();
        double compHoursPercent = Math.min(100, (double) compHours/compHoursReq * 100);
        totalHoursLabel.setText(totalHours+"/"+ totalHoursReq);
        totalHoursBar.setProgress(totalHoursPercent/100);
        totalHoursPercentage.setText(decimalFormat.format((totalHoursPercent))+"%");
        extensionHoursLabel.setText(extensionHours+"/"+extensionHoursReq);
        extensionHoursBar.setProgress(extensionHoursPercent/100);
        extensionHoursPercentage.setText(decimalFormat.format((extensionHoursPercent))+"%");
        compHoursLabel.setText(compHours+"/"+compHoursReq);
        compHoursBar.setProgress(compHoursPercent/100);
        compHoursPercentage.setText(decimalFormat.format((compHoursPercent))+"%");
        semestersUntilCompletion = history.semestersUntilCompletion(compEng);
        completionLabel.setText("Semestres até conclusão: "+semestersUntilCompletion);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        coloredButtons = new ArrayList<>();
        coloredButtons.add(mainButton);
        coloredButtons.add(historyButton);
        coloredButtons.add(missingButton);
        coloredButtons.add(certificatesButton);
        coloredButtons.add(treesButton);
    }

    private void recolorButtons(int selectedPage) {
        for (int i = 0; i < coloredButtons.size(); i++) {
            JFXButton button = coloredButtons.get(i);
            button.getStyleClass().remove("submenu-chosen");
            button.getStyleClass().remove("submenu-not-chosen");
            if (i == selectedPage) {
                button.getStyleClass().add("submenu-chosen");
            }
            else {
                button.getStyleClass().add("submenu-not-chosen");
            }
        }
    }

    private void adjustFont() {
        titleTextLabel.setFont(ProgramFacade.getTitleFont());
        mainButton.setFont(ProgramFacade.getTextFont());
        historyButton.setFont(ProgramFacade.getTextFont());
        missingButton.setFont(ProgramFacade.getTextFont());
        certificatesButton.setFont(ProgramFacade.getTextFont());
        treesButton.setFont(ProgramFacade.getTextFont());
        reportGenerateButton.setFont(ProgramFacade.getTextFont());
        totalHoursTextLabel.setFont(ProgramFacade.getTextFont());
        totalHoursLabel.setFont(ProgramFacade.getTextFont());
        totalHoursPercentage.setFont(ProgramFacade.getTextFont());
        extensionHoursTextLabel.setFont(ProgramFacade.getTextFont());
        extensionHoursLabel.setFont(ProgramFacade.getTextFont());
        extensionHoursPercentage.setFont(ProgramFacade.getTextFont());
        compHoursTextLabel.setFont(ProgramFacade.getTextFont());
        compHoursLabel.setFont(ProgramFacade.getTextFont());
        compHoursPercentage.setFont(ProgramFacade.getTextFont());
        completionLabel.setFont(ProgramFacade.getTextFont());
        removeHistoryButton.setFont(ProgramFacade.getTextFont());
    }

    @FXML
    private void visualizeCertificates(ActionEvent event) {
        rootPane.getChildren().setAll(certificateView);
        certificateView.prefHeightProperty().bind(rootPane.heightProperty());
        certificateView.prefWidthProperty().bind(rootPane.widthProperty());
        displayCertificatesController.reload();
        recolorButtons(3);
    }

    @FXML
    private void visualizeStudentHistory(ActionEvent event) {
        StudentHistoryInterface history = StudentFacade.getCurrentUserHistory();
        rootPane.getChildren().setAll(studentHistoryView);
        studentHistoryView.prefHeightProperty().bind(rootPane.heightProperty());
        studentHistoryView.prefWidthProperty().bind(rootPane.widthProperty());
        viewStudentHistoryController.reload(history);
        recolorButtons(1);
    }

    @FXML
    private void visualizeMissingClasses(ActionEvent event) {
        StudentHistoryInterface history = StudentFacade.getCurrentUserHistory();
        GradCourse compEng = GradCourseManager.compEngCourse;
        rootPane.getChildren().setAll(missingClassesView);
        missingClassesView.prefHeightProperty().bind(rootPane.heightProperty());
        missingClassesView.prefWidthProperty().bind(rootPane.widthProperty());
        viewMissingClassesController.reload(history, compEng);
        recolorButtons(2);
    }

    @FXML
    void displayCourseTree(ActionEvent event) {
        rootPane.getChildren().setAll(displayCoursesTree);
        displayCoursesTree.prefHeightProperty().bind(rootPane.heightProperty());
        displayCoursesTree.prefWidthProperty().bind(rootPane.widthProperty());
        classesTreeDisplayController.reload();
        recolorButtons(4);
    }

    @FXML
    private void visualizeProgress(ActionEvent event) {
        rootPane.getChildren().setAll(courseProgressAnchorPane);
        recolorButtons(0);
        reload();
    }

    @FXML
    private void generatePDFReport(ActionEvent event) {
        StudentHistoryInterface studentHistory = StudentFacade.getCurrentUserHistory();
        GradCourse compEng = GradCourseManager.compEngCourse;
        ReportWriter reportWriter = new PDFReportWriter();
        Path path = Paths.get(".//res/historico/");
        if (!Files.exists(path)) {
            try {
                Files.createDirectory(path);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        studentHistory.generateReport(".//res/historico/relatorio_de_ucs.pdf", compEng, reportWriter);
    }

    @FXML
    private void removeHistory(ActionEvent event) {
        StudentFacade.removeCurrentUserHistory();
    }

    public void reload() {
        StudentHistoryInterface history = StudentFacade.getCurrentUserHistory();
        GradCourse compEng = GradCourseManager.compEngCourse;
        adjustFont();
        courseProgressAnchorPane.prefHeightProperty().bind(rootPane.heightProperty());
        courseProgressAnchorPane.prefWidthProperty().bind(rootPane.widthProperty());
        if (certificateView == null) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("display-certificates-2.fxml"));
                certificateView = loader.load();
                displayCertificatesController = loader.getController();
            } catch (IOException e) {
                certificateView = null;
            }
        }
        displayCertificatesController.reload();
        if (missingClassesView == null) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("view-missing-classes.fxml"));
                missingClassesView = loader.load();
                viewMissingClassesController = loader.getController();
            } catch (IOException e) {
                missingClassesView = null;
            }
        }
        viewMissingClassesController.reload(history, compEng);
        if (studentHistoryView == null) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("view-student-history.fxml"));
                studentHistoryView = loader.load();
                viewStudentHistoryController = loader.getController();
            } catch (IOException e) {
                studentHistoryView = null;
            }
        }
        viewStudentHistoryController.reload(history);
        if (displayCoursesTree == null) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("classes-tree-display.fxml"));
                displayCoursesTree = loader.load();
                classesTreeDisplayController = loader.getController();
            } catch (IOException e) {
                displayCoursesTree = null;
            }
        }
        classesTreeDisplayController.reload();
        loadHistoryInformation();
    }
}
