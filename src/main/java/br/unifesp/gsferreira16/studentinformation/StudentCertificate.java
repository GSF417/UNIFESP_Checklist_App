package br.unifesp.gsferreira16.studentinformation;

public class StudentCertificate implements StudentCertificateI {

    private String name;
    private String type;
    private int hourCount;
    private int semester;

    public StudentCertificate(String name, String type, int hourCount, int semester) {
        this.name = name;
        this.type = type;
        this.hourCount = hourCount;
        this.semester = semester;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public int getHourCount() {
        return hourCount;
    }

    public int getSemester() { return semester; }
}
