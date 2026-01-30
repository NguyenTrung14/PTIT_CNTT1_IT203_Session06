class Employee {
    private String empId;
    private String empName;
    private double salary;

    public Employee() {
        this.empId = "Chua co";
        this.empName = "Chua co";
        this.salary = 0;
    }

    public Employee(String empId, String empName) {
        this.empId = empId;
        this.empName = empName;
        this.salary = 0;
    }

    public Employee(String empId, String empName, double salary) {
        this.empId = empId;
        this.empName = empName;
        this.salary = salary;
    }

    public void displayInfo() {
        System.out.println("Ma nhan vien: " + empId);
        System.out.println("Ten nhan vien: " + empName);
        System.out.println("Luong: " + salary);
        System.out.println("--------------------------");
    }
}

public class session06_ex4 {
    public static void main(String[] args) {
        Employee e1 = new Employee();
        Employee e2 = new Employee("NV01", "Nguyen Van A");
        Employee e3 = new Employee("NV02", "Tran Thi B", 150000);

        e1.displayInfo();
        e2.displayInfo();
        e3.displayInfo();
    }
}
