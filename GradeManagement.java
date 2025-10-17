import java.util.*;

class Student {
    String name;
    int[] marks = new int[3];
    int total;
    double avg;
    char grade;

    void calculate() {
        total = 0;
        for (int m : marks) total += m;
        avg = total / 3.0;
        if (avg >= 90) grade = 'A';
        else if (avg >= 75) grade = 'B';
        else if (avg >= 50) grade = 'C';
        else grade = 'F';
    }

    void display() {
        System.out.printf("%-10s %5d %5d %5d  %5d  %7.2f  %3c%n",
            name, marks[0], marks[1], marks[2], total, avg, grade);
    }
}

public class GradeManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> list = new ArrayList<>();

        while (true) {
            System.out.println("\n1.Add Student  2.View All  3.Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            if (ch == 1) {
                Student s = new Student();
                System.out.print("Enter name: ");
                s.name = sc.next();
                System.out.print("Enter 3 marks: ");
                for (int i = 0; i < 3; i++) s.marks[i] = sc.nextInt();
                s.calculate();
                list.add(s);
            } else if (ch == 2) {
                System.out.printf("%-10s %5s %5s %5s  %5s  %7s  %3s%n",
                        "Name","M1","M2","M3","Total","Average","Grade");
                for (Student s : list) s.display();
            } else break;
        }
        sc.close();
    }
}
