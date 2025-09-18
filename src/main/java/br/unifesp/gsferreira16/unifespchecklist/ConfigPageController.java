package br.unifesp.gsferreira16.unifespchecklist;

import br.unifesp.gsferreira16.programconfig.ProgramFacade;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.text.Font;

import java.net.URL;
import java.util.ResourceBundle;

public class ConfigPageController implements Initializable {
    
    private HelloController controller;

    @FXML
    private Label configLabel;

    @FXML
    private Label fontSizeLabel;

    @FXML
    private Label fontSizeNumber;

    @FXML
    private Slider fontSlider;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        fontSlider.valueProperty().addListener(new ChangeListener<Number>() {
            @Override
            public void changed(ObservableValue<? extends Number> observableValue, Number old_val, Number new_val) {
                setFontSize(new_val.intValue());
                ProgramFacade.setFontSize(new_val.intValue());
            }
        });
    }

    private void setFontSize(int size) {
        fontSizeNumber.setText(String.format(size+""));
        fontSizeLabel.setFont(ProgramFacade.getTextFont());
        configLabel.setFont(ProgramFacade.getTextFont());
        controller.adjustFont();
    }

    public void reload(HelloController controller) {
        this.controller = controller;
        setFontSize(ProgramFacade.getFontSize());
    }
}
