import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Scanner;

class MiniProject1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> studentIds = new ArrayList<>();
        ArrayList<String> studentNames = new ArrayList<>();
        ArrayList<Integer> studentMarks = new ArrayList<>();
        LinkedList<String> attendance = new LinkedList<>();
        int choice;

        do {
            System.out.println("====================================");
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
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter Student ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter Student Name: ");
                String name = sc.nextLine();
                System.out.print("Enter Student Marks: ");
                int marks = sc.nextInt();
                sc.nextLine();
                if (marks < 0 || marks > 100) {
                    System.out.println("Invalid Marks! Enter marks between 0 and 100.");
                } else {
                    studentIds.add(id);
                    studentNames.add(name);
                    studentMarks.add(marks);
                    System.out.println("Student Added Successfully!");
                }
            } else if (choice == 2) {
                if (studentNames.isEmpty()) {
                    System.out.println("No Students Found!");
                } else {
                    System.out.println("--------- STUDENT RECORDS ---------");
                    System.out.println("ID\tStudent Name\tMarks");
                    for (int i = 0; i < studentNames.size(); i++) {
                        System.out.println(studentIds.get(i) + "\t" + studentNames.get(i) + "\t\t" + studentMarks.get(i));
                    }
                    System.out.println("Total Students: " + studentNames.size());
                }
            } else if (choice == 3) {
                System.out.print("Enter Student Name: ");
                String name = sc.nextLine();
                if (studentNames.contains(name)) {
                    int index = studentNames.indexOf(name);
                    System.out.println("Student Found!");
                    System.out.println("ID: " + studentIds.get(index));
                    System.out.println("Name: " + studentNames.get(index));
                    System.out.println("Marks: " + studentMarks.get(index));
                } else {
                    System.out.println("Student Not Found!");
                }
            } else if (choice == 4) {
                System.out.print("Enter Student Name: ");
                String name = sc.nextLine();
                if (studentNames.contains(name)) {
                    int index = studentNames.indexOf(name);
                    System.out.print("Enter New Marks: ");
                    int newMarks = sc.nextInt();
                    sc.nextLine();
                    if (newMarks < 0 || newMarks > 100) {
                        System.out.println("Invalid Marks! Enter marks between 0 and 100.");
                    } else {
                        studentMarks.set(index, newMarks);
                        System.out.println("Student Marks Updated Successfully!");
                        System.out.println("ID: " + studentIds.get(index));
                        System.out.println("Name: " + studentNames.get(index));
                        System.out.println("Marks: " + studentMarks.get(index));
                    }
                } else {
                    System.out.println("Student Not Found!");
                }
            } else if (choice == 5) {
                System.out.print("Enter Student Name: ");
                String name = sc.nextLine();
                if (studentNames.contains(name)) {
                    int index = studentNames.indexOf(name);
                    studentIds.remove(index);
                    studentNames.remove(index);
                    studentMarks.remove(index);
                    System.out.println("Student Removed Successfully!");
                } else {
                    System.out.println("Student Not Found!");
                }
            } else if (choice == 6) {
                System.out.print("Enter Student Name for Attendance: ");
                String name = sc.nextLine();
                if (!studentNames.contains(name)) {
                    System.out.println("Student Not Found in Records!");
                } else {
                    System.out.println("1. Add at Beginning");
                    System.out.println("2. Add at End");
                    System.out.print("Enter Choice: ");
                    int attChoice = sc.nextInt();
                    sc.nextLine();
                    if (attChoice == 1) {
                        attendance.addFirst(name);
                        System.out.println(name + " Added at Beginning of Attendance.");
                    } else if (attChoice == 2) {
                        attendance.addLast(name);
                        System.out.println(name + " Added at End of Attendance.");
                    } else {
                        System.out.println("Invalid Choice!");
                    }
                }
            } else if (choice == 7) {
                if (attendance.isEmpty()) {
                    System.out.println("No Students Present!");
                } else {
                    System.out.println("--------- ATTENDANCE LIST ---------");
                    for (String s : attendance) {
                        System.out.println(s);
                    }
                    System.out.println("Total Present Students: " + attendance.size());
                }
            } else if (choice == 8) {
                System.out.print("Enter Student Name to Remove from Attendance: ");
                String name = sc.nextLine();
                if (attendance.contains(name)) {
                    attendance.remove(name);
                    System.out.println(name + " Removed from Attendance.");
                } else {
                    System.out.println("Student Not Found in Attendance!");
                }
            } else if (choice == 9) {
                if (studentMarks.isEmpty()) {
                    System.out.println("No Students Found!");
                } else {
                    int highest = Collections.max(studentMarks);
                    int lowest = Collections.min(studentMarks);
                    int sum = 0;
                    int above75 = 0;
                    for (int m : studentMarks) {
                        sum += m;
                        if (m > 75) {
                            above75++;
                        }
                    }
                    double average = (double) sum / studentMarks.size();
                    System.out.println("Total Students: " + studentNames.size());
                    System.out.println("Highest Marks: " + highest);
                    System.out.println("Lowest Marks: " + lowest);
                    System.out.println("Average Marks: " + average);
                    System.out.println("Students Above 75: " + above75);
                }
            } else if (choice == 10) {
                if (studentNames.isEmpty()) {
                    System.out.println("No Students Found!");
                } else {
                    ArrayList<String> sortedNames = new ArrayList<>(studentNames);
                    Collections.sort(sortedNames);
                    System.out.println("Student Names in Alphabetical Order: " + sortedNames);
                    Collections.reverse(sortedNames);
                    System.out.println("Student Names in Reverse Order: " + sortedNames);
                    for (int i = 0; i < studentNames.size() - 1; i++) {
                        for (int j = 0; j < studentNames.size() - i - 1; j++) {
                            if (studentNames.get(j).compareToIgnoreCase(studentNames.get(j + 1)) > 0) {
                                String tempName = studentNames.get(j);
                                studentNames.set(j, studentNames.get(j + 1));
                                studentNames.set(j + 1, tempName);
                                int tempMarks = studentMarks.get(j);
                                studentMarks.set(j, studentMarks.get(j + 1));
                                studentMarks.set(j + 1, tempMarks);
                                int tempId = studentIds.get(j);
                                studentIds.set(j, studentIds.get(j + 1));
                                studentIds.set(j + 1, tempId);
                            }
                        }
                    }
                    System.out.println("Student List Sorted Successfully!");
                }
            } else if (choice == 11) {
                System.out.println("Thank You! Exiting...");
                studentNames.clear();
                studentMarks.clear();
                studentIds.clear();
                attendance.clear();
            } else {
                System.out.println("Invalid Choice! Please Try Again.");
            }
            System.out.println("------------------------------------");
        } while (choice != 11);

        sc.close();
    }
}