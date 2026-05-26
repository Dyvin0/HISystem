import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner exe = new Scanner(System.in);

        int choice;
        for (; ; ) {
            System.out.println("1. Add Patient");
            System.out.println("2. Add Doctor");

        }
        switch (choice) {
            case 1 -> {
                System.out.print("Enter patient name: ");
                String pname = exe.next();

                System.out.print("Enter patient id: ");
                int pid = exe.nextInt();

                System.out.print("Enter age: ");
                int page = exe.nextInt();

                System.out.print("Enter gender: ");
                String pgender = exe.next();
                break;
            }
            case 2 -> {
                System.out.print("Enter doctor name: ");
                String dname = exe.next();

                System.out.print("Enter doctor id: ");
                int did = exe.nextInt();

                System.out.print("Enter specialization: ");
                String spec = exe.next();

                System.out.print("Enter gender: ");
                String dgender = exe.next();

                System.out.print("Enter age: ");
                int dage = exe.nextInt();

                break;
            }
        }
    }

}
