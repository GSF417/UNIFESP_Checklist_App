package br.unifesp.gsferreira16.studentinformation;

public class StudentCourse implements StudentCourseI {

    private String name, status;
    private String code;

    public StudentCourse(String name, String status, String code) {
        this.name = name;
        this.status = status;
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getStatus() {
        return status;
    }

    public String getCode() {
        return code;
    }

    public boolean checkIfSuccess() {
        return status.equals("APROVADO") || status.equals("CUMPRIDO");
    }

}
