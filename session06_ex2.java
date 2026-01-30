import java.util.Scanner;

class Account {
    private String userName;
    private String passWord;
    private String email;

    public Account(String userName, String passWord, String email) {
        this.userName = userName;
        this.passWord = passWord;
        this.email = email;
    }

    public void displayInfo() {
        System.out.println("Ho va ten: " + userName);
        System.out.println("Email: " + email);
        System.out.println("--------------------------");
    }

    public void setPassWord() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Moi ban nhap mat khau moi: ");
        String newPassWord = sc.nextLine();
        System.out.print("Moi ban xac nhan mat khau: ");
        String confirmPassWord = sc.nextLine();
        if (newPassWord.trim().isEmpty() || confirmPassWord.trim().isEmpty()) {
            System.out.println("Mat khau khong duoc de trong!");
        } else if (newPassWord.equals(confirmPassWord)) {
            passWord = newPassWord;
            System.out.println("Doi mat khau thanh cong!");
        } else {
            System.out.println("Mat khau xac nhan khong khop!");
        }
    }
}

public class session06_ex2 {
    public static void main(String[] args) {
        Account acc = new Account(
                "nguyenvana",
                "123456",
                "vana@gmail.com");

        acc.displayInfo();
        acc.setPassWord();
    }
}
