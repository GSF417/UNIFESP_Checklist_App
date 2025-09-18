package br.unifesp.gsferreira16.gradcoursemanager;

import br.unifesp.gsferreira16.complementaryhours.ComplementaryHours;

public class GradCourseManager {

    public static GradCourse compEngCourse = initCompEngCourse();

    public static GradCourse setupGradCourse(String name,
                                             String[] obligatoryCourses,
                                             int electivesReq,
                                             int electivesAddHours,
                                             int electivesExtHoursReq,
                                             int electivesCompHoursReq,
                                             ComplementaryHours compHours) {
        GradCourse gradCourse = new GradCourse(name, compHours);
        gradCourse.setElectivesRequirement(electivesReq);
        gradCourse.setElectivesAdditionalHours(electivesAddHours);
        gradCourse.setElectivesRequirement(electivesExtHoursReq);
        gradCourse.setCompHoursRequirement(electivesCompHoursReq);
        return gradCourse;
    }

    public static GradCourse initCompEngCourse() {
        GradCourse compEng = GradCourse.createGradCourseFromIDFile("Engenharia de Computação", "res/CompEngIDs.txt");
        compEng.setElectivesRequirement(4);
        compEng.setElectivesAdditionalHours(360);
        compEng.setExtHoursRequirement(72);
        compEng.setCompHoursRequirement(108);
        compEng.addCompHours("EC-I", 60, 30, 1);
        compEng.addCompHours("EC-II", 40, 20, 1);
        compEng.addCompHours("EC-III", 20, 10, 0);
        compEng.addCompHours("EC-IV", 30, 10, 0);
        compEng.addCompHours("EC-V", 50, -1, 0);
        compEng.addCompHours("EC-VI", 20, 10, 2);
        compEng.addCompHours("EC-VII", 40, -1, 0);
        //compEng.print();
        compEng.calculateTotalHoursReq();
        return compEng;
    }
}
