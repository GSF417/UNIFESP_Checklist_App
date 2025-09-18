package br.unifesp.gsferreira16.historyextractor;

import br.unifesp.gsferreira16.studentinformation.StudentHistory;

public class HistoryExtractor implements HistoryExtractorI {

    private String stripNonNumberStart(String text) {
        String[] linebreakSplit = text.split("\n");
        StringBuilder finalString = new StringBuilder();
        StringBuilder head = null;
        for (String s : linebreakSplit) {
            String[] splitResult = s.split(" ");
            String lastElement = splitResult[splitResult.length - 1].trim();
            /* Check if we already got head */
            if (head != null) {
                head.append(" ").append(s.trim());
            }
            if (lastElement.equals("APROVADO") ||
                    lastElement.equals("REPROVADO") ||
                    lastElement.equals("CUMPRIDO") ||
                    lastElement.equals("CURSO") ||
                    lastElement.equals("REPROV./FREQ")) {
                if (head == null) head = new StringBuilder(s.trim());
                finalString.append(head).append("\n");
                head = null;
                continue;
            }
            /* Look for numbers on first element */
            try {
                Integer.parseInt(splitResult[0].trim());
            } catch (NumberFormatException e) {
                continue;
            }
            /* If we found a number, we make it the head */
            head = new StringBuilder(s.trim());
        }
        return finalString.toString();
    }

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

    private String[] getAllNames(String text) {
        String textOnlyNumberStart = stripNonNumberStart(text);
        String[] splitResult = textOnlyNumberStart.split("\n");
        String[] names = new String[splitResult.length-1];
        for (int i = 0; i < splitResult.length - 1; i++) {
            String[] lineSplit = splitResult[i+1].split(" ");
            String codeElement = lineSplit[5].trim();
            String lastElement = lastElementCheck(lineSplit[lineSplit.length - 1].trim(), lineSplit[lineSplit.length - 2].trim());
            int iter = 6;
            names[i] = "";
            String compare = lineSplit[iter].trim();
            while (!compare.equals("UNIDADE") && !compare.equals("ESTÁGIO") && !compare.equals("COMPLEMENTARES")) {
                names[i] = names[i] + lineSplit[iter].trim() + " ";
                iter++;
                compare = lineSplit[iter].trim();
            }
            names[i] = names[i].trim();
            if (names[i].equals("ATIVIDADES")) {
                names[i] = "ATIVIDADES COMPLEMENTARES - ENG COMPUTAÇÃO";
            }
            names[i] = names[i].trim() + " + " + lastElement.trim() + " + "+codeElement;
        }
        return names;
    }

    public StudentHistory extractCoursesFromText(String text) {
        String[] nameList = getAllNames(text);
        return StudentHistory.generateFromNameList(nameList);
    }
}
