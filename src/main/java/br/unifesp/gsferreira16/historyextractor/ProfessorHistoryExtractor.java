package br.unifesp.gsferreira16.historyextractor;

import br.unifesp.gsferreira16.studentinformation.StudentHistory;

import java.io.IOException;
import java.util.ArrayList;

public class ProfessorHistoryExtractor implements HistoryExtractorI{

    private HistExtractorLoggerI logger;

    private String lastElementCheck(String curr, String prev) {
        String lastElement = curr;
        if (lastElement.equals("CURSO")) {
            lastElement = "EM CURSO";
        }
        if (lastElement.equals("CUMPRIDO") && prev.equals("NÃO")) {
            lastElement = "NÃO CUMPRIDO";
        }
        return lastElement;
    }

    private String[] findAllNumberStart(String text) throws IOException {
        ArrayList<String> names = new ArrayList<>();
        String[] lineBreakSplit = text.split("\n");
        String code = "";
        String name = "";
        String status = "";
        boolean fetchNext = false;
        boolean addToFinal = false;
        try {
            for (String s : lineBreakSplit) {
                String[] splitResult = s.split(" ");
                StringBuilder nameBuilder = new StringBuilder();
                if (addToFinal) {
                    String result = name.trim() + "+" + status.trim() + "+" + code.trim();
                    names.add(result);
                    logger.log(result);
                    addToFinal = false;
                }

                // Check if first element is a number
                try {
                    Integer.parseInt(splitResult[0].trim());

                    // Check if second element is -
                    if (!splitResult[1].equals("-")) continue;
                } catch (NumberFormatException e) {
                    if (!fetchNext) continue;
                }

                if (fetchNext) {
                    status = lastElementCheck(splitResult[splitResult.length - 1], splitResult[splitResult.length-2]);
                    addToFinal = true;
                    fetchNext = false;
                    continue;
                }
                code = splitResult[0].trim();
                for (int i = 2; i < splitResult.length; i++) {
                    nameBuilder.append(splitResult[i]);
                    nameBuilder.append(" ");
                }
                name = nameBuilder.toString();
                name = name.trim();
                fetchNext = true;
            }
        } catch (Exception e) {
            logger.log(e.getMessage());
        }
        return names.toArray(new String[0]);
    }

    private String[] getAllNames(String text) {
        String[] result;
        try {
            result = findAllNumberStart(text);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public StudentHistory extractCoursesFromText(String text) {
        //name+status+code
        String[] nameList;
        try {
            //logger = new HistExtractorLogger(java.time.LocalDateTime.now().toString().replace(":","-")+".txt");
            logger = new EmptyLogger();

            nameList = getAllNames(text);
            logger.finish();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return StudentHistory.generateFromNameList(nameList);
    }
}
