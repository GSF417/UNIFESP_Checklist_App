package br.unifesp.gsferreira16.programconfig;

import javafx.scene.text.Font;

public interface ConfigOptions {

    public void setFontSize(int fontSize);

    public int getFontSize();

    public Font getTitleFont();

    public Font getTextFont();
}
