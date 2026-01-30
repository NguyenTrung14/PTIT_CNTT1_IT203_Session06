class Student {
    private String studentId;
    private String fullName;
    private int birthYear;
    private double avgScore;

    public Student(String studentId, String fullName, int birthYear, double avgScore) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.birthYear = birthYear;
        this.avgScore = avgScore;
    }

    public void displayInfo() {
        System.out.println("Ma sinh vien: " + studentId);
        System.out.println("Ho ten: " + fullName);
        System.out.println("Nam sinh: " + birthYear);
        System.out.println("Diem trung binh: " + avgScore);
        System.out.println("--------------------------");
    }
}

public class session06_ex1 {

    public static void main(String[] args) {
        Student sv1 = new Student("SV001", "Nguyen Van A", 2003, 8.5);
        Student sv2 = new Student("SV002", "Tran Thi B", 2004, 7.8);

        sv1.displayInfo();
        sv2.displayInfo();
    }

}