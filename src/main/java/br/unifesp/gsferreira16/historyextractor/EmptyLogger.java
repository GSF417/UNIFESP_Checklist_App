package br.unifesp.gsferreira16.historyextractor;

import java.io.IOException;

public class EmptyLogger implements HistExtractorLoggerI {

    @Override
    public void log(String text) throws IOException {

    }

    @Override
    public void finish() throws IOException {

    }
}
