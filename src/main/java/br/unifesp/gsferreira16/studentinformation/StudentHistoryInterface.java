package br.unifesp.gsferreira16.studentinformation;

import br.unifesp.gsferreira16.complementaryhours.ComplementaryHours;
import br.unifesp.gsferreira16.gradcoursemanager.GradCourse;
import br.unifesp.gsferreira16.reportwriter.ReportWriter;

import java.util.Map;

public interface StudentHistoryInterface {

    public Map<String, Integer> getCertificateHoursMap(ComplementaryHours referenceCompHours);

    public void addCourse(String code, StudentCourse studentCourse);

    public void addCertificate(StudentCertificate certificate);

    public void removeCertificate(String name);

    public StudentCertificateI getCertificate(String name);

    public int getCertificateCount();

    public int compareCompletedTotalHours(GradCourse gradCourse);

    public int compareExtensionHours(GradCourse gradCourse);

    public int compareComplementaryHours(GradCourse gradCourse);

    public void setupCompletionStatus(GradCourse gradCourse);

    public Map<String, StudentCourseStatus> getCompletionStatus();

    public Map<String, StudentCertificateI> getCertificateMap();

    public Map<String, StudentCourseI> getCoursesMap();

    public StudentCourseI getCourse(String code);

    public int semestersUntilCompletion(GradCourse gradCourse);

    public void generateReport(String filePath, GradCourse gradCourse, ReportWriter reportWriter);
}
