package br.unifesp.gsferreira16.classmenumanager;

import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.scene.control.ProgressBar;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.stream.Stream;

public class ClassMenuExtractor implements Runnable {

    private boolean isDone = false;
    private ProgressBar progressBar;
    private static final String pathToUCs = FileSystems.getDefault().getPath("res", "UCs").toString();

    public ClassMenuExtractor (ProgressBar progressBar) {
        this.progressBar = progressBar;
    }

    public boolean getDone() {
        return isDone;
    }

    private static class SeekQueue {
        private SeekQueue next;

        private SEEK_TYPE seekType;

        public SeekQueue() {
            seekType = SEEK_TYPE.NONE;
        }

        public SEEK_TYPE getSeekType() {
            return seekType;
        }

        public void enqueue(SEEK_TYPE nextSeek) {
            //System.out.println("[ENQUEUE] - "+nextSeek);
            if (seekType == SEEK_TYPE.NONE) {
                seekType = nextSeek;
                next = new SeekQueue();
                return;
            }
            next.enqueue(nextSeek);
        }

        public SEEK_TYPE peek() {
            return seekType;
        }

        public SEEK_TYPE consume() {
            //System.out.println("[CONSUME] - "+seekType);
            SEEK_TYPE tempSeek = seekType;
            if (seekType == SEEK_TYPE.NONE) {
                next = null;
            }
            else {
                seekType = next.consume();
            }

            return tempSeek;
        }

        public void reset() {
            //System.out.println("[RESET] - "+seekType);
            seekType = SEEK_TYPE.NONE;
            next = null;
        }
    }

    private enum SEEK_TYPE {
        NONE,
        PREREQS,
        TOTAL_TIME,
        THEORY_TIME,
        PRACTICE_TIME,
        EXTENSION_TIME
    }

    public void getClassMenu(File file) {
        ClassMenu classMenu = null;
        try {
            PDDocument readDoc = Loader.loadPDF(file);
            PDFTextStripper docStripper = new PDFTextStripper();
            String fileString = docStripper.getText(readDoc);
            classMenu = acquireClassMenuFromText(fileString);
            readDoc.close();
        } catch (IOException e) {
            System.err.println("No file found!");
        }
        if (classMenu != null) {
            ClassMenuManager.addClassMenu(classMenu);
        }
    }

    private void catchPreReqs(ArrayList<String> list, String text, SeekQueue seekQueue) {
        if (seekQueue.peek() != SEEK_TYPE.PREREQS) {
            return;
        }
        String[] splitCompare = text.split(" ");
        for (String string : splitCompare) {
            String s = string.trim();
            try {
                list.add(Integer.parseInt(s) + "");
                //System.out.println("Pre requisito: "+s);
            } catch (NumberFormatException ignored) {

            }
        }
    }

    private static int catchTime(String text, int currTime, SeekQueue seekQueue, SEEK_TYPE expectedCatch) {
        if (seekQueue.peek() != expectedCatch) {
            return currTime;
        }
        int time = 0;
        String[] splitResult = text.split(":");
        for (int i = 4; i > 0; i--) {
            try {
                String splitCompare = splitResult[splitResult.length - 1].trim().substring(0, i);
                time = Integer.parseInt(splitCompare);
                seekQueue.consume();
            } catch (NumberFormatException | StringIndexOutOfBoundsException ignored) {
                continue;
            }
            break;
        }
        /*
        try {
            String splitCompare = splitResult[splitResult.length - 1].trim().substring(0, 3);
            time = Integer.parseInt(splitCompare);
            seekQueue.consume();
        } catch (NumberFormatException | StringIndexOutOfBoundsException e1) {
            try {
                String splitCompare = splitResult[splitResult.length - 1].trim().substring(0, 2);
                time = Integer.parseInt(splitCompare);
                seekQueue.consume();
                //System.out.println(seekQueue.consume()+" obtido: " + time);
            } catch (NumberFormatException | StringIndexOutOfBoundsException e2) {
                try {
                    String splitCompare = splitResult[splitResult.length - 1].trim().substring(0, 1);
                    time = Integer.parseInt(splitCompare);
                    seekQueue.consume();
                    //System.out.println(seekQueue.consume() + " obtido: " + time);
                } catch (NumberFormatException | StringIndexOutOfBoundsException e3) {
                    time = 0;
                }
            }
        }
        */
        return time;
    }

    public ClassMenu acquireClassMenuFromText(String text) {
        ClassMenu classMenu = null;
        String[] splitResult = text.split("\n");
        SeekQueue seekQueue = new SeekQueue();

        String unidadeCurricular = null;
        String ucCode = null;
        ArrayList<String> preReqList = new ArrayList<String>();
        int totalTime = 0;
        int theoryTime = 0;
        int practicalTime = 0;
        int extensionTime = 0;
        for (String s: splitResult) {
            String splitCheck = s.trim();
            //System.out.println(splitCheck);
            String[] splitCompare;
            if (splitCheck.toLowerCase().contains("unidade curricular (uc):") && unidadeCurricular == null) {
                splitCompare = splitCheck.split(":");
                unidadeCurricular = "";
                for (int j = 1; j < splitCompare.length; j++) {
                    if (j > 1) unidadeCurricular += " ";
                    unidadeCurricular += splitCompare[j].trim();
                }
                //System.out.println("Nome - "+ unidadeCurricular);
            }
            if (splitCheck.toLowerCase().contains("código da uc:")) {
                splitCompare = splitCheck.split(":");
                try {
                    ucCode = splitCompare[1].trim();
                } catch (ArrayIndexOutOfBoundsException e) {
                    //System.out.println("Código de UC não encontrado para: "+unidadeCurricular+"!");
                    ucCode = "";
                }
                //System.out.println("Código - "+ ucCode);
            }
            if (splitCheck.toLowerCase().contains("pré-requisito")) {
                seekQueue.enqueue(SEEK_TYPE.PREREQS);
            }
            if (splitCheck.toLowerCase().contains("carga") &&
                    splitCheck.toLowerCase().contains("horária") &&
                    splitCheck.toLowerCase().contains("total")) {
                seekQueue.reset();
                seekQueue.enqueue(SEEK_TYPE.TOTAL_TIME);
            }
            if (splitCheck.toLowerCase().contains("carga") &&
                splitCheck.toLowerCase().contains("horária") &&
                splitCheck.toLowerCase().contains("teórica")) {
                seekQueue.enqueue(SEEK_TYPE.THEORY_TIME);
            }
            if (splitCheck.toLowerCase().contains("carga") &&
                    splitCheck.toLowerCase().contains("horária") &&
                    splitCheck.toLowerCase().contains("prática")) {
                seekQueue.enqueue(SEEK_TYPE.PRACTICE_TIME);
            }
            if (splitCheck.toLowerCase().contains("carga") &&
                    splitCheck.toLowerCase().contains("horária") &&
                    splitCheck.toLowerCase().contains("extensão")) {
                seekQueue.enqueue(SEEK_TYPE.EXTENSION_TIME);
            }
            if (splitCheck.toLowerCase().contains("ementa")) {
                seekQueue.reset();
            }

            catchPreReqs(preReqList, splitCheck, seekQueue);
            extensionTime = catchTime(splitCheck, extensionTime, seekQueue, SEEK_TYPE.EXTENSION_TIME);
            practicalTime = catchTime(splitCheck, practicalTime, seekQueue, SEEK_TYPE.PRACTICE_TIME);
            theoryTime = catchTime(splitCheck, theoryTime, seekQueue, SEEK_TYPE.THEORY_TIME);
            totalTime = catchTime(splitCheck, totalTime, seekQueue, SEEK_TYPE.TOTAL_TIME);
            //System.out.println(totalTime+" "+theoryTime+" "+practicalTime+" "+extensionTime);
        }

        String[] allPreReqs = new String[preReqList.size()];
        allPreReqs = preReqList.toArray(allPreReqs);

        classMenu = new ClassMenu(unidadeCurricular,
                                  ucCode,
                                  allPreReqs,
                                  totalTime,
                                  theoryTime,
                                  practicalTime,
                                  extensionTime);
        //System.out.println("ClassMenu created for: "+unidadeCurricular+" "+ucCode);
        try {
            new ObjectMapper().writeValue(new File("res/UC_JSON/"+classMenu.getCode()+".json"), classMenu);
        } catch (IOException e) {
            System.out.println("[CLASSMENU EXTRACTOR] Could not write JSON for "+ucCode);
            throw new RuntimeException(e);
        }
        return classMenu;
    }

    public synchronized void acquireClassMenusFromFolder() {
        Path folderPaths = Paths.get(pathToUCs);
        Object[] paths;

        try (Stream<Path> subPaths = Files.walk(folderPaths)) {
            paths = subPaths.toArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        for (int i = 0; i < paths.length; i++) {
            if (!(paths[i] instanceof Path)) continue;
            File file = ((Path)paths[i]).toFile();
            if (!file.exists()) continue;
            getClassMenu(file);
            double progress = (double) i / paths.length;
            progressBar.setProgress(progress);
        }
    }

    @Override
    public void run() {
        acquireClassMenusFromFolder();
    }
}
