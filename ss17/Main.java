package ss17;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentManager manager =
                new StudentManager();

        int choice;

        do {

            System.out.println("\n===== MENU =====");

            System.out.println("1. Them sinh vien");
            System.out.println("2. Them khoa hoc");
            System.out.println("3. Ghi danh");
            System.out.println("4. Hien thi");
            System.out.println("5. Cap nhat diem");
            System.out.println("0. Thoat");

            choice =
                    Integer.parseInt(
                            sc.nextLine()
                    );

            switch (choice) {

                case 1:

                    System.out.print("Ten: ");
                    String name =
                            sc.nextLine();

                    System.out.print("Email: ");
                    String email =
                            sc.nextLine();

                    manager.addStudent(
                            new Student(name, email)
                    );

                    break;

                case 2:

                    System.out.print("Ten khoa hoc: ");
                    String title =
                            sc.nextLine();

                    System.out.print("So tin chi: ");
                    int credits =
                            Integer.parseInt(sc.nextLine());

                    manager.addCourse(
                            new Course(title, credits)
                    );

                    break;

                case 3:

                    System.out.print("Student ID: ");
                    int sid =
                            Integer.parseInt(sc.nextLine());

                    System.out.print("Course ID: ");
                    int cid =
                            Integer.parseInt(sc.nextLine());

                    manager.enrollStudent(sid, cid);

                    break;

                case 4:

                    manager.listStudentsAndGrades();

                    break;

                case 5:

                    System.out.print("Student ID: ");
                    sid =
                            Integer.parseInt(sc.nextLine());

                    System.out.print("Course ID: ");
                    cid =
                            Integer.parseInt(sc.nextLine());

                    System.out.print("Grade: ");
                    double grade =
                            Double.parseDouble(sc.nextLine());

                    manager.updateStudentGrade(
                            sid,
                            cid,
                            grade
                    );

                    break;
            }

        } while (choice != 0);
    }
}
