package br.unifesp.gsferreira16.programconfig;

import br.unifesp.gsferreira16.historyextractor.HistoryExtractor;
import br.unifesp.gsferreira16.historyextractor.HistoryExtractorI;
import br.unifesp.gsferreira16.historyextractor.ProfessorHistoryExtractor;
import javafx.scene.text.Font;

public class ProgramFacade {

    private static final ConfigOptions configOptions = new ProgramConfig();
    private static final HistoryExtractorI studentHistoryExtractorInterface = new HistoryExtractor();
    private static final HistoryExtractorI historyExtractorInterface = new ProfessorHistoryExtractor();

    private static boolean toggleHistExtractor = true;

    public static Font getTitleFont() {
        return configOptions.getTitleFont();
    }

    public static Font getTextFont() {
        return configOptions.getTextFont();
    }

    public static int getFontSize() {
        return configOptions.getFontSize();
    }

    public static void setFontSize(int fontSize) {
        configOptions.setFontSize(fontSize);
    }

    public static void setHistExtractor(boolean setup) {
        toggleHistExtractor = setup;
    }

    public static HistoryExtractorI getHistoryExtractor() {
        if (toggleHistExtractor) return historyExtractorInterface;
        return studentHistoryExtractorInterface;
    }
}
