package br.unifesp.gsferreira16.reportwriter;

import br.unifesp.gsferreira16.gradcoursemanager.GradCourse;
import br.unifesp.gsferreira16.studentinformation.StudentHistoryInterface;

public interface ReportWriter {

    public void writeStudentReportToFile(String filePath,
                                         GradCourse gradCourse,
                                         StudentHistoryInterface historyInterface);
}
