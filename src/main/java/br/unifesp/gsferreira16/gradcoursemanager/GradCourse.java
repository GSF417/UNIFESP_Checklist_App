package br.unifesp.gsferreira16.gradcoursemanager;

import br.unifesp.gsferreira16.classmenumanager.ClassMenu;
import br.unifesp.gsferreira16.classmenumanager.ClassMenuManager;
import br.unifesp.gsferreira16.complementaryhours.ComplementaryHours;
import br.unifesp.gsferreira16.complementaryhours.ComplementaryHoursChecker;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.*;

public class GradCourse {

    private final Set<String> courseIDs = new HashSet<String>();
    private int totalHoursRequirement;
    private int electivesRequirement;
    private int electivesAdditionalHours;
    private int extHoursRequirement;
    private int compHoursRequirement;
    private ComplementaryHours compHours;
    private String name;

    public GradCourse(String name) {
        this.name = name;
        compHours = new ComplementaryHours();
    }

    public GradCourse(String name, ComplementaryHours compHours) {
        this.name = name;
        this.compHours = compHours;
    }

    public static GradCourse createGradCourseFromIDFile(String name, String filePath) {
        GradCourse gradCourse = new GradCourse(name);
        try {
            Scanner scanner = new Scanner(Paths.get(filePath));
            while (scanner.hasNextLine()) {
                try {
                    String next = scanner.nextLine();
                    Integer.parseInt(next);
                    gradCourse.addCourseID(next);
                } catch (NumberFormatException e) {
                    System.err.println("[GradCourse Generation] - Non-number ID encountered and ignored!");
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        gradCourse.calculateTotalHoursReq();
        return gradCourse;
    }

    public Set<String> getCourseIDs() {
        return courseIDs;
    }

    public void setCompHoursRequirement(int compHoursRequirement) { this.compHoursRequirement = compHoursRequirement; }

    public int getCompHoursRequirement() { return compHoursRequirement; }

    public int getElectivesRequirement() {
        return electivesRequirement;
    }

    public void setElectivesRequirement(int electivesRequirement) {
        this.electivesRequirement = electivesRequirement;
    }

    public int getExtHoursRequirement() {
        return extHoursRequirement;
    }

    public void setExtHoursRequirement(int extHoursRequirement) {
        this.extHoursRequirement = extHoursRequirement;
    }

    public int getElectivesAdditionalHours() {
        return electivesAdditionalHours;
    }

    public void setElectivesAdditionalHours(int electivesAdditionalHours) {
        this.electivesAdditionalHours = electivesAdditionalHours;
    }

    public int getTotalHoursReq() {
        return totalHoursRequirement;
    }

    public void addCompHours(String key, int limit, int certificateCap, int semesterLimit) {
        compHours.putHoursType(key, limit, certificateCap, semesterLimit);
    }

    public int getCompHoursLimit(String type) {
        return compHours.getLimitForType(type);
    }

    public ComplementaryHours getCompHours() { return compHours; }

    public ComplementaryHoursChecker createNewChecker() {
        return new ComplementaryHoursChecker(compHours);
    }

    public void addCourseID(String id) {
        if (courseIDs.contains(id)) return;
        courseIDs.add(id);
    }

    public boolean checkIfCourseID(String id) {
        return courseIDs.contains(id);
    }

    public void calculateTotalHoursReq() {
        int totalHours = 0;
        for (String s: courseIDs) {
            ClassMenu classMenu = ClassMenuManager.getClassMenu(s);
            if (classMenu == null) {
                continue;
            }
            totalHours += classMenu.getTotalTime();
        }
        totalHoursRequirement = totalHours + electivesAdditionalHours;
    }

    public Set<ClassMenu> getCoursesWithPreReqs() {
        Set<ClassMenu> courses = new HashSet<ClassMenu>();
        for (String code: courseIDs) {
            ClassMenu classMenu = ClassMenuManager.getClassMenu(code);
            if (classMenu == null) {
                System.out.println(code+" is a null class menu!");
                continue;
            }
            if (classMenu.preReqCount() <= 0) continue;
            courses.add(classMenu);
        }
        return courses;
    }
}
