package br.unifesp.gsferreira16.historyextractor;

import br.unifesp.gsferreira16.studentinformation.StudentHistory;

public interface HistoryExtractorI {

    public StudentHistory extractCoursesFromText(String text);
}
