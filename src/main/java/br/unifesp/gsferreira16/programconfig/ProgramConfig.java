package br.unifesp.gsferreira16.programconfig;

import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class ProgramConfig implements ConfigOptions {

    private int fontSize = 20;
    private Font titleFont;
    private Font textFont;

    public ProgramConfig() {
        titleFont = Font.font(Font.getDefault().getName(), FontWeight.BOLD, fontSize+2);
        textFont = Font.font(Font.getDefault().getName(), fontSize);
    }

    public void setFontSize(int fontSize) {
        this.fontSize = fontSize;
        titleFont = Font.font(Font.getDefault().getName(), FontWeight.BOLD, fontSize+2);
        textFont = Font.font(Font.getDefault().getName(), fontSize);
    }

    public int getFontSize() {
        return fontSize;
    }

    @Override
    public Font getTitleFont() {
        return titleFont;
    }

    @Override
    public Font getTextFont() {
        return textFont;
    }
}
