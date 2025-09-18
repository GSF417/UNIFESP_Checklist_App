package br.unifesp.gsferreira16.historyextractor;

import java.io.IOException;

public interface HistExtractorLoggerI {

    public void log(String text) throws IOException;

    public void finish() throws IOException;
}
