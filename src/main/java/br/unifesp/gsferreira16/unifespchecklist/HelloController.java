package br.unifesp.gsferreira16.unifespchecklist;

import br.unifesp.gsferreira16.classmenumanager.ClassMenuExtractor;
import br.unifesp.gsferreira16.classmenumanager.ClassMenuManager;
import br.unifesp.gsferreira16.gradcoursemanager.GradCourseManager;
import br.unifesp.gsferreira16.programconfig.ProgramFacade;
import com.jfoenix.controls.JFXButton;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class HelloController implements Initializable {

    @FXML
    private AnchorPane mainMenuPage;

    @FXML
    private JFXButton addButton1;

    @FXML
    private JFXButton addButton2;

    @FXML
    private JFXButton configButton1;

    @FXML
    private JFXButton configButton2;

    @FXML
    private JFXButton importButton1;

    @FXML
    private JFXButton importButton2;

    @FXML
    private JFXButton menuButton1;

    @FXML
    private JFXButton menuButton2;

    @FXML
    private JFXButton viewButton1;

    @FXML
    private JFXButton viewButton2;

    private List<JFXButton> coloredButtons;

    @FXML
    private AnchorPane mainScreenPane;

    private AnchorPane addPagePane;
    private InsertionController insertionController;

    private AnchorPane importClassMenuPane;
    private ImportClassMenuController importClassMenuController;

    private AnchorPane visualizePagePane;
    private ProgressVisualizeController progressVisualizeController;

    private AnchorPane configPagePane;
    private ConfigPageController configPageController;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        coloredButtons = new ArrayList<>();
        coloredButtons.add(menuButton1);
        coloredButtons.add(addButton1);
        coloredButtons.add(viewButton1);
        coloredButtons.add(configButton1);
        coloredButtons.add(importButton1);

        ClassMenuManager.setupLinksFromFile("res/ClassLinking.txt");
        //ClassMenuExtractor.acquireClassMenusFromFolder();
        GradCourseManager.initCompEngCourse();
    }

    private void recolorButtons(int selectedPage) {
        for (int i = 0; i < coloredButtons.size(); i++) {
            JFXButton button = coloredButtons.get(i);
            button.getStyleClass().remove("menu-chosen");
            button.getStyleClass().remove("menu-not-chosen");
            if (i == selectedPage) {
                button.getStyleClass().add("menu-chosen");
            }
            else {
                button.getStyleClass().add("menu-not-chosen");
            }
        }
    }

    @FXML
    private void loadAddPage(ActionEvent event) {
        if (addPagePane == null) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("auto-insertion.fxml"));
                addPagePane = loader.load();
                insertionController = loader.getController();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        mainScreenPane.getChildren().setAll(addPagePane);
        AnchorPane.setTopAnchor(addPagePane, 5.0);
        AnchorPane.setBottomAnchor(addPagePane, 5.0);
        AnchorPane.setLeftAnchor(addPagePane, 5.0);
        AnchorPane.setRightAnchor(addPagePane, 5.0);
        addPagePane.prefWidthProperty().bind(mainScreenPane.widthProperty());
        addPagePane.prefHeightProperty().bind(mainScreenPane.heightProperty());
        insertionController.reload();
        recolorButtons(1);
    }

    @FXML
    private void loadImportClassMenuPage(ActionEvent event) {
        if (importClassMenuPane == null) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("import-class-menu.fxml"));
                importClassMenuPane = loader.load();
                importClassMenuController = loader.getController();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        mainScreenPane.getChildren().setAll(importClassMenuPane);
        AnchorPane.setTopAnchor(importClassMenuPane, 5.0);
        AnchorPane.setBottomAnchor(importClassMenuPane, 5.0);
        AnchorPane.setLeftAnchor(importClassMenuPane, 5.0);
        AnchorPane.setRightAnchor(importClassMenuPane, 5.0);
        importClassMenuController.reload();
        recolorButtons(4);
    }

    @FXML
    private void loadVisualizePage(ActionEvent event) {
        if (visualizePagePane == null) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("progress-visualize.fxml"));
                visualizePagePane = loader.load();
                progressVisualizeController = loader.getController();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        mainScreenPane.getChildren().setAll(visualizePagePane);
        AnchorPane.setTopAnchor(visualizePagePane, 5.0);
        AnchorPane.setBottomAnchor(visualizePagePane, 5.0);
        AnchorPane.setLeftAnchor(visualizePagePane, 5.0);
        AnchorPane.setRightAnchor(visualizePagePane, 5.0);
        progressVisualizeController.reload();
        recolorButtons(2);
    }

    @FXML
    private void loadMainMenu(ActionEvent event) {
        mainScreenPane.getChildren().setAll(mainMenuPage);
        recolorButtons(0);
    }

    @FXML
    private void loadConfigPage(ActionEvent event) {
        if (configPagePane == null) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("config-page.fxml"));
                configPagePane = loader.load();
                configPageController = loader.getController();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        mainScreenPane.getChildren().setAll(configPagePane);
        AnchorPane.setTopAnchor(configPagePane, 5.0);
        AnchorPane.setBottomAnchor(configPagePane, 5.0);
        AnchorPane.setLeftAnchor(configPagePane, 5.0);
        AnchorPane.setRightAnchor(configPagePane, 5.0);
        configPageController.reload(this);
        recolorButtons(3);
    }

    public void adjustFont() {
        addButton1.setFont(ProgramFacade.getTextFont());
        viewButton1.setFont(ProgramFacade.getTextFont());
        importButton1.setFont(ProgramFacade.getTextFont());
        configButton1.setFont(ProgramFacade.getTextFont());
        menuButton1.setFont(ProgramFacade.getTextFont());
        addButton2.setFont(ProgramFacade.getTextFont());
        viewButton2.setFont(ProgramFacade.getTextFont());
        importButton2.setFont(ProgramFacade.getTextFont());
        configButton2.setFont(ProgramFacade.getTextFont());
        menuButton2.setFont(ProgramFacade.getTextFont());
    }

}