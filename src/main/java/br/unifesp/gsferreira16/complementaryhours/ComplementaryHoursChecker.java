package br.unifesp.gsferreira16.complementaryhours;

import br.unifesp.gsferreira16.studentinformation.StudentCertificate;
import br.unifesp.gsferreira16.studentinformation.StudentCertificateI;

import java.util.HashMap;
import java.util.Map;

public class ComplementaryHoursChecker {

    private final ComplementaryHours referenceComplementaryHours;
    private final Map<String, Integer> semestersTracking;

    public ComplementaryHoursChecker(ComplementaryHours referenceComplementaryHours) {
        semestersTracking = new HashMap<>();
        this.referenceComplementaryHours = referenceComplementaryHours;
    }

    public void checkCertificateCap(StudentCertificateI certificate) {
        String type = certificate.getType();
        int currentHours = semestersTracking.getOrDefault(type, 0);
        int certHours = certificate.getHourCount();
        int acquiredHours = referenceComplementaryHours.checkLimitForType(certificate.getType(), certHours, currentHours);
        semestersTracking.put(certificate.getType(), acquiredHours);
    }

    public void checkIfSemesterFilled(StudentCertificateI certificate) {
        String type = certificate.getType();
        int acquiredHours = 0;
        int certHours = certificate.getHourCount();
        int semester = certificate.getSemester();
        String nameHandle = type+"-"+semester;
        int currentHours = semestersTracking.getOrDefault(nameHandle, -1);
        if (currentHours == -1) {
            acquiredHours = Math.min(referenceComplementaryHours.getCertificateCapForType(type), certHours);
            semestersTracking.put(nameHandle, acquiredHours);
            //System.out.println(acquiredHours);
            return;
        }
        acquiredHours = Math.min(currentHours+certHours, referenceComplementaryHours.getCertificateCapForType(type));
        semestersTracking.put(nameHandle, acquiredHours);
        //System.out.println(acquiredHours);
    }

    public void checkIfYearFilled(StudentCertificateI certificate) {
        String type = certificate.getType();
        int acquiredHours = 0;
        int certHours = certificate.getHourCount();
        int semester = certificate.getSemester();
        if (semester % 2 == 1) {
            semester = semester - 1;
        }
        String nameHandle = type+"-"+semester;
        int currentHours = semestersTracking.getOrDefault(nameHandle, -1);
        if (currentHours == -1) {
            acquiredHours = Math.min(referenceComplementaryHours.getCertificateCapForType(type), certHours);
            semestersTracking.put(nameHandle, acquiredHours);
            return;
        }
        acquiredHours = Math.min(currentHours+certHours, referenceComplementaryHours.getCertificateCapForType(type));
        semestersTracking.put(nameHandle, acquiredHours);
    }

    public int sumAllCertificates() {
        int sum = 0;
        for (Integer i: semestersTracking.values()) {
            sum += i;
        }
        return sum;
    }

    public int getHoursForType(Map<String, StudentCertificateI> studentCertificateList, String typeWanted) {
        int hours = 0;
        semestersTracking.clear();
        for (StudentCertificateI certificate: studentCertificateList.values()) {
            String type = certificate.getType();
            if (!type.equals(typeWanted)) continue;
            int semesterGap = referenceComplementaryHours.getSemesterGapForType(type);
            switch (semesterGap) {
                case 1 -> checkIfSemesterFilled(certificate);
                case 2 -> checkIfYearFilled(certificate);
                default -> checkCertificateCap(certificate);
            };
        }
        hours = sumAllCertificates();
        return hours;
    }

    public int getTotalHours(Map<String, StudentCertificateI> studentCertificateList) {
        int hours = 0;
        semestersTracking.clear();
        for (StudentCertificateI certificate: studentCertificateList.values()) {
            String type = certificate.getType();
            int semesterGap = referenceComplementaryHours.getSemesterGapForType(type);
            switch (semesterGap) {
                case 1 -> checkIfSemesterFilled(certificate);
                case 2 -> checkIfYearFilled(certificate);
                default -> checkCertificateCap(certificate);
            };
        }
        hours = sumAllCertificates();
        return hours;
    }
}
