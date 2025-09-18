package br.unifesp.gsferreira16.studentinformation;

import br.unifesp.gsferreira16.classmenumanager.ClassMenu;
import br.unifesp.gsferreira16.classmenumanager.ClassMenuManager;
import br.unifesp.gsferreira16.complementaryhours.ComplementaryHours;
import br.unifesp.gsferreira16.complementaryhours.ComplementaryHoursChecker;
import br.unifesp.gsferreira16.gradcoursemanager.GradCourse;
import br.unifesp.gsferreira16.reportwriter.ReportWriter;

import java.util.*;

public class StudentHistory implements StudentHistoryInterface {

    private final Map<String, StudentCourseI> coursesMap;
    private Map<String, StudentCourseStatus> completionStatus;
    private final Map<String, StudentCertificateI> certificatesList;

    public StudentHistory() {
        this.coursesMap = new HashMap<>();
        this.certificatesList = new HashMap<>();
    }

    public Map<String, Integer> getCertificateHoursMap(ComplementaryHours referenceCompHours) {
        Map<String, Integer> certificatesMap = new HashMap<>();
        for (StudentCertificateI certificate : certificatesList.values()) {
            String certificateType = certificate.getType();
            ComplementaryHoursChecker compChecker = new ComplementaryHoursChecker(referenceCompHours);
            certificatesMap.put(certificateType, compChecker.getHoursForType(getCertificateMap(), certificateType));
        }
        return certificatesMap;
    }

    public static StudentHistory generateFromNameList(String[] names) {
        StudentHistory list = new StudentHistory();
        for (String s: names) {
            String[] splitResult = s.split("\\+");
            String name = splitResult[0].trim();
            String status = splitResult[1].trim();
            String code = splitResult[2].trim();
            StudentCourseI c = new StudentCourse(name, status, code);
            list.coursesMap.put(code, c);
        }
        return list;
    }

    public void addCourse(String code, StudentCourse studentCourse) {
        coursesMap.put(code, studentCourse);
    }

    public void addCertificate(StudentCertificate certificate) {
        this.certificatesList.put(certificate.getName(), certificate);
    }

    public void removeCertificate(String key) {
        this.certificatesList.remove(key);
    }

    public StudentCertificateI getCertificate(String key) {
        return this.certificatesList.get(key);
    }

    public int getCertificateCount() {
        return this.certificatesList.size();
    }

    public int compareCompletedTotalHours(GradCourse gradCourse) {
        int hours = 0;
        int electiveHours = 0;
        Set<String> courseIDs = gradCourse.getCourseIDs();
        for (String code: courseIDs) {
            StudentCourseI studentCourse = coursesMap.get(code);
            if (studentCourse == null) {
                List<String> linkedCourses = ClassMenuManager.getLinkForCode(code);
                studentCourse = checkLinkedCourses(linkedCourses);
            }
            if (studentCourse == null) continue;
            if (!studentCourse.checkIfSuccess()) {
                //System.out.println("UC nao concluida: "+studentCourse.getName()+"; "+studentCourse.getCode());
                continue;
            }
            ClassMenu classMenu = ClassMenuManager.getClassMenu(code);
            hours += classMenu.getTotalTime();
            //System.out.println("UC concluida: "+studentCourse.getName()+"; "+classMenu.getTotalTime()+"; "+hours+"/"+gradCourse.getTotalHoursReq());
        }
        for (String keyCode: coursesMap.keySet()) {
            StudentCourseI studentCourse = coursesMap.get(keyCode);
            boolean obligatoryCourse = courseIDs.contains(keyCode);
            if (obligatoryCourse) continue;
            ClassMenu course = ClassMenuManager.getClassMenu(keyCode);
            if (course == null) continue;
            if (!studentCourse.checkIfSuccess()) continue;
            //System.out.println("Elective Course: "+course.getName()+"; "+course.getCode()+"; "+course.getTotalTime());


            if (gradCourse.getElectivesAdditionalHours() > electiveHours) {
                electiveHours = Math.min(gradCourse.getElectivesAdditionalHours(),
                                         electiveHours + course.getTotalTime());
            }
        }
        //System.out.println("Elective Hours: "+electiveHours);
        hours = hours + electiveHours;
        return hours;
    }

    public int compareExtensionHours(GradCourse gradCourse) {
        int hours = 0;
        for (String code: gradCourse.getCourseIDs()) {
            StudentCourseI studentCourse = coursesMap.get(code);
            if (studentCourse == null) continue;
            if (!studentCourse.checkIfSuccess()) {
                continue;
            }
            ClassMenu classMenu = ClassMenuManager.getClassMenu(code);
            hours += classMenu.getExtensionTime();
        }
        return hours;
    }

    public int compareComplementaryHours(GradCourse gradCourse) {
        int hours = 0;
        StudentCourseI studentCourse = this.getCourse("7469");
        if (studentCourse != null) {
            hours = 108;
        }
        ComplementaryHoursChecker checker = gradCourse.createNewChecker();
        hours += checker.getTotalHours(certificatesList);
        return hours;
    }

    private StudentCourseI checkLinkedCourses(List<String> linkedCourses) {
        if (linkedCourses == null) return null;
        for (String s: linkedCourses) {
            StudentCourseI course = getCourse(s);
            if (course != null) return course;
        }
        return null;
    }

    private boolean checkPreReqsCompletion(String code, Map<String, StudentCourseStatus> completionStatus) {
        // If key exists, we already checked this code
        boolean preReqsCompleted = true;
        if (completionStatus.containsKey(code)) {
            return completionStatus.get(code).equals(StudentCourseStatus.COMPLETED);
        }
        ClassMenu classMenu = ClassMenuManager.getClassMenu(code);
        if (classMenu == null) {
            completionStatus.put(code, StudentCourseStatus.MISSING);
            return false;
        }
        String[] preReqs = classMenu.getPreReqs();
        for (String preReq : preReqs) {
            preReqsCompleted = preReqsCompleted && checkPreReqsCompletion(preReq, completionStatus);
        }
        StudentCourseI studentCourse = coursesMap.get(code);
        if (studentCourse == null) {
            List<String> linkedCourses = ClassMenuManager.getLinkForCode(code);
            studentCourse = checkLinkedCourses(linkedCourses);
        }
        if (studentCourse == null) {
            //System.out.println("Student Course of code: "+code+" returned null!");
            completionStatus.put(code, preReqsCompleted ? StudentCourseStatus.READY : StudentCourseStatus.MISSING);
            return false;
        }
        if (studentCourse.checkIfSuccess()) {
            completionStatus.put(code, StudentCourseStatus.COMPLETED);
            return true;
        }
        completionStatus.put(code, StudentCourseStatus.READY);
        return false;
    }

    private int courseCheckDepth(String code, Map<String, StudentCourseStatus> completionStatus) {
        code = code.trim();
        if (completionStatus.getOrDefault(code, StudentCourseStatus.MISSING).equals(StudentCourseStatus.COMPLETED)) return 0;
        int depth = 0;
        ClassMenu classMenu = ClassMenuManager.getClassMenu(code);
        if (classMenu == null) {
            //System.out.println("[COURSE CHECK] Class Menu of code "+code+" returned null!");
            return 0;
        }
        for (String preReq: classMenu.getPreReqs()) {
            depth = Math.max(depth, courseCheckDepth(preReq, completionStatus));
        }
        StudentCourseI studentCourse = coursesMap.get(code);
        if (studentCourse == null) {
            //System.out.println("[COURSE CHECK] Student Course of code "+code+" returned null!");
            depth += 1;
            return depth;
        }
        if (!studentCourse.checkIfSuccess()) {
            //System.out.println("[COURSE CHECK] Student Course of name "+studentCourse.getName()+" and code "+code+" had no success!");
            depth += 1;
        }
        return depth;
    }

    public void setupCompletionStatus(GradCourse gradCourse) {
        Set<ClassMenu> courses = gradCourse.getCoursesWithPreReqs();
        completionStatus = new HashMap<>();
        for (ClassMenu classMenu: courses) {
            //System.out.println(classMenu.getName()+" "+classMenu.getCode());
            String code = classMenu.getCode();
            checkPreReqsCompletion(code.trim(), completionStatus);
        }
    }

    public Map<String, StudentCourseStatus> getCompletionStatus() {
        return completionStatus;
    }

    public Map<String, StudentCourseI> getCoursesMap() {
        return coursesMap;
    }

    public Map<String, StudentCertificateI> getCertificateMap() {
        return certificatesList;
    }

    public StudentCourseI getCourse(String code) {
        return coursesMap.get(code);
    }

    public int semestersUntilCompletion(GradCourse gradCourse) {
        int semesters = 0;
        setupCompletionStatus(gradCourse);
        for (String code: completionStatus.keySet()) {
            //System.out.println("Semesters check: "+code+" "+completionStatus.get(code));
            semesters = Math.max(semesters, courseCheckDepth(code, completionStatus));
        }
        return semesters;
    }

    public void generateReport(String filePath,
                               GradCourse gradCourse,
                               ReportWriter reportWriter) {
        reportWriter.writeStudentReportToFile(filePath, gradCourse, this);
    }
}
