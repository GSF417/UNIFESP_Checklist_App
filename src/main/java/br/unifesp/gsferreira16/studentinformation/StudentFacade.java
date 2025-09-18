package br.unifesp.gsferreira16.studentinformation;

import br.unifesp.gsferreira16.historyextractor.HistoryExtractorI;
import br.unifesp.gsferreira16.programconfig.ProgramFacade;
import br.unifesp.gsferreira16.unifespchecklist.DisplayCertificatesController;

import java.util.Map;

public class StudentFacade {

    private static StudentHistoryInterface currentUserHistory = new StudentHistory();
    private static DisplayCertificatesController displayCertificatesController;

    public static void setDisplayCertificatesController(DisplayCertificatesController controller) {
        displayCertificatesController = controller;
    }

    public static void extractCoursesFromText(String text) {
        HistoryExtractorI histExtractor = ProgramFacade.getHistoryExtractor();
        currentUserHistory = histExtractor.extractCoursesFromText(text);
    }

    public static boolean addCertificateToCurrentUser(StudentCertificate certificate) {
        if (currentUserHistory == null) return false;
        currentUserHistory.addCertificate(certificate);
        return true;
    }

    public static void removeCertificateFromCurrentUser(String key) {
        if (currentUserHistory == null) return;
        currentUserHistory.removeCertificate(key);
        displayCertificatesController.reload();
    }

    public static void removeCurrentUserHistory() {
        currentUserHistory = new StudentHistory();
    }

    public static StudentCertificateI getCertificateFromCurrentUser(String key) {
        return currentUserHistory.getCertificate(key);
    }

    public static Map<String, StudentCertificateI> getCertificateMapFromCurrentUser() { return currentUserHistory.getCertificateMap(); }

    public static StudentHistoryInterface getCurrentUserHistory() {
        return currentUserHistory;
    }
}
