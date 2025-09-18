package br.unifesp.gsferreira16.historyextractor;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class HistExtractorLogger implements HistExtractorLoggerI {

    private final FileWriter writer;

    public HistExtractorLogger(String loggingURL) throws IOException {
        File myObj = new File(loggingURL);
        if (myObj.createNewFile()) {
            System.out.println("File created: " + myObj.getName());
        } else {
            System.out.println("File already exists.");
        }
        this.writer = new FileWriter(loggingURL);
    }

    public void log(String text) throws IOException {
        writer.write(text+"\n");
    }

    public void finish() throws IOException {
        writer.close();
    }
}
