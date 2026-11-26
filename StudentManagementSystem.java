import java.util.*;

public class StudentManagementSystem {

    static ArrayList<Integer> studentIds = new ArrayList<>();
    static ArrayList<String> studentNames = new ArrayList<>();
    static ArrayList<Integer> studentMarks = new ArrayList<>();

    static LinkedList<String> attendanceList = new LinkedList<>();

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
            System.out.println("Invalid Marks! Marks should be between 0 and 100.");
            return;
        }

        studentIds.add(id);
        studentNames.add(name);
        studentMarks.add(marks);

        System.out.println("Student Added Successfully!");
    }

    public static void displayStudents() {
        if (studentNames.isEmpty()) {
            System.out.println("No Student Records Found.");
            return;
        }

        System.out.println("\n--------- STUDENT RECORDS ---------");
        System.out.printf("%-10s %-20s %-10s%n", "ID", "Name", "Marks");

        for (int i = 0; i < studentNames.size(); i++) {
            System.out.printf("%-10d %-20s %-10d%n",
                    studentIds.get(i),
                    studentNames.get(i),
                    studentMarks.get(i));
        }

        System.out.println("Total Students: " + studentNames.size());
    }

    public static void searchStudent() {
        sc.nextLine();
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        int index = studentNames.indexOf(name);

        if (index != -1) {
            System.out.println("Student Found!");
            System.out.println("ID : " + studentIds.get(index));
            System.out.println("Name : " + studentNames.get(index));
            System.out.println("Marks : " + studentMarks.get(index));
        } else {
            System.out.println("Student Not Found.");
        }
    }

    public static void updateMarks() {
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        int index = studentNames.indexOf(name);

        if (index != -1) {
            System.out.print("Enter New Marks: ");
            int marks = sc.nextInt();

            if (marks < 0 || marks > 100) {
                System.out.println("Invalid Marks.");
                return;
            }

            studentMarks.set(index, marks);

            System.out.println("Marks Updated Successfully!");
        } else {
            System.out.println("Student Not Found.");
        }
    }

    public static void removeStudent() {
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        int index = studentNames.indexOf(name);

        if (index != -1) {
            studentIds.remove(index);
            studentNames.remove(index);
            studentMarks.remove(index);

            System.out.println("Student Removed Successfully!");
        } else {
            System.out.println("Student Not Found.");
        }
    }

    public static void addAttendance() {
        sc.nextLine();

        System.out.println("1. Add First");
        System.out.println("2. Add Last");
        System.out.print("Choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        if (choice == 1) {
            attendanceList.addFirst(name);
        } else {
            attendanceList.addLast(name);
        }

        System.out.println("Attendance Added.");
    }

    public static void displayAttendance() {
        if (attendanceList.isEmpty()) {
            System.out.println("Attendance List Empty.");
            return;
        }

        System.out.println("\nPresent Students:");
        for (String student : attendanceList) {
            System.out.println(student);
        }

        System.out.println("Total Present Students: " + attendanceList.size());
    }

    public static void removeAttendance() {
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        if (attendanceList.remove(name)) {
            System.out.println("Attendance Removed.");
        } else {
            System.out.println("Student Not Found in Attendance.");
        }
    }

    public static void studentStatistics() {
        if (studentMarks.isEmpty()) {
            System.out.println("No Student Data Available.");
            return;
        }

        int highest = Collections.max(studentMarks);
        int lowest = Collections.min(studentMarks);

        int total = 0;
        int above75 = 0;

        for (int mark : studentMarks) {
            total += mark;

            if (mark > 75) {
                above75++;
            }
        }

        double average = (double) total / studentMarks.size();

        System.out.println("\n------ STUDENT STATISTICS ------");
        System.out.println("Total Students : " + studentMarks.size());
        System.out.println("Highest Marks : " + highest);
        System.out.println("Lowest Marks : " + lowest);
        System.out.println("Average Marks : " + average);
        System.out.println("Students Above 75 : " + above75);
    }

    public static void sortStudents() {
        if (studentNames.isEmpty()) {
            System.out.println("No Students Available.");
            return;
        }

        ArrayList<String> temp = new ArrayList<>(studentNames);

        Collections.sort(temp);

        System.out.println("\nStudents in Alphabetical Order:");
        for (String name : temp) {
            System.out.println(name);
        }

        Collections.reverse(temp);

        System.out.println("\nStudents in Reverse Order:");
        for (String name : temp) {
            System.out.println(name);
        }
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n====================================");
            System.out.println("     STUDENT MANAGEMENT SYSTEM");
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

            choice = sc.nextInt();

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
                    updateMarks();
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
                    studentStatistics();
                    break;

                case 10:
                    sortStudents();
                    break;

                case 11:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 11);
    }
}