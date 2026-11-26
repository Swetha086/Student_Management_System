import java.util.*;

public class Main {

    static ArrayList<String> studentNames = new ArrayList<>();
    static ArrayList<Integer> studentMarks = new ArrayList<>();
    static LinkedList<String> attendance = new LinkedList<>();

    static Scanner sc = new Scanner(System.in);

    public static void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Student Marks: ");
        int marks = sc.nextInt();

        if (marks < 0 || marks > 100) {
            System.out.println("Invalid Marks! Enter between 0 and 100.");
            return;
        }

        studentNames.add(name);
        studentMarks.add(marks);

        System.out.println("Student Added Successfully!");
    }

    public static void displayStudents() {
        if (studentNames.isEmpty()) {
            System.out.println("No Student Records Found!");
            return;
        }

        System.out.println("\n--------- STUDENT RECORDS ---------");
        System.out.println("Student Name\tMarks");

        for (int i = 0; i < studentNames.size(); i++) {
            System.out.println(studentNames.get(i) + "\t\t" + studentMarks.get(i));
        }

        System.out.println("Total Students: " + studentNames.size());
    }

    public static void searchStudent() {
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        int index = studentNames.indexOf(name);

        if (studentNames.contains(name)) {
            System.out.println("Student Found!");
            System.out.println("Name: " + studentNames.get(index));
            System.out.println("Marks: " + studentMarks.get(index));
        } else {
            System.out.println("Student Not Found!");
        }
    }

    public static void updateStudent() {
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        int index = studentNames.indexOf(name);

        if (index != -1) {
            System.out.print("Enter New Marks: ");
            int marks = sc.nextInt();

            if (marks < 0 || marks > 100) {
                System.out.println("Invalid Marks!");
                return;
            }

            studentMarks.set(index, marks);
            System.out.println("Student Marks Updated Successfully!");
        } else {
            System.out.println("Student Not Found!");
        }
    }

    public static void removeStudent() {
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        int index = studentNames.indexOf(name);

        if (index != -1) {
            studentNames.remove(index);
            studentMarks.remove(index);

            attendance.remove(name);

            System.out.println("Student Removed Successfully!");
        } else {
            System.out.println("Student Not Found!");
        }
    }

    public static void addAttendance() {
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        if (!studentNames.contains(name)) {
            System.out.println("Student Does Not Exist!");
            return;
        }

        if (attendance.contains(name)) {
            System.out.println("Attendance Already Added!");
            return;
        }

        System.out.print("Add at beginning or end? (1/2): ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {
            attendance.addFirst(name);
            System.out.println("Added at Beginning!");
        } else if (choice == 2) {
            attendance.addLast(name);
            System.out.println("Added at End!");
        } else {
            System.out.println("Invalid Choice!");
        }
    }

    public static void displayAttendance() {
        if (attendance.isEmpty()) {
            System.out.println("No Attendance Records!");
            return;
        }

        System.out.println("\nPresent Students:");

        for (String name : attendance) {
            System.out.println(name);
        }

        System.out.println("Total Present Students: " + attendance.size());
    }

    public static void removeAttendance() {
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        if (attendance.contains(name)) {
            attendance.remove(name);
            System.out.println("Attendance Removed Successfully!");
        } else {
            System.out.println("Student Not Found in Attendance!");
        }
    }

    public static void statistics() {
        if (studentMarks.isEmpty()) {
            System.out.println("No Student Records Found!");
            return;
        }

        int highest = Collections.max(studentMarks);
        int lowest = Collections.min(studentMarks);

        int sum = 0;
        int count = 0;

        for (int marks : studentMarks) {
            sum += marks;

            if (marks > 75) {
                count++;
            }
        }

        double average = (double) sum / studentMarks.size();

        System.out.println("Total Students: " + studentNames.size());
        System.out.println("Highest Marks: " + highest);
        System.out.println("Lowest Marks: " + lowest);
        System.out.printf("Average Marks: %.2f%n", average);
        System.out.println("Students Above 75: " + count);
    }

    public static void sortNames() {
        if (studentNames.isEmpty()) {
            System.out.println("No Student Records Found!");
            return;
        }

        ArrayList<String> sortedNames = new ArrayList<>(studentNames);

        Collections.sort(sortedNames);

        System.out.println("Names in Alphabetical Order:");
        System.out.println(sortedNames);

        Collections.reverse(sortedNames);

        System.out.println("Names in Reverse Order:");
        System.out.println(sortedNames);
    }

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n====================================");
            System.out.println("       STUDENT MANAGEMENT SYSTEM");
            System.out.println("====================================");

            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student Marks");
            System.out.println("5. Remove Student");
            System.out.println("6. Add Student Attendance");
            System.out.println("7. Display Attendance");
            System.out.println("8. Remove Attendance");
            System.out.println("9. Display Student Statistics");
            System.out.println("10. Sort Student Names");
            System.out.println("11. Exit");

            System.out.print("Enter Your Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    removeStudent();
                    break;

                case 6:
                    addAttendance();
                    break;

                case 7:
                    displayAttendance();
                    break;

                case 8:
                    removeAttendance();
                    break;

                case 9:
                    statistics();
                    break;

                case 10:
                    sortNames();
                    break;

                case 11:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}