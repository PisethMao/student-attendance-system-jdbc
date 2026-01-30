package co.istad.jdbc.view;

import co.istad.jdbc.model.Student;
import co.istad.jdbc.service.StudentService;
import co.istad.jdbc.util.ConsoleFx;
import co.istad.jdbc.util.InputUtil;

import java.time.LocalDate;
import java.util.List;

import static co.istad.jdbc.util.ConsoleColor.*;

public class StudentView {
    private final StudentService studentService;

    public StudentView(StudentService studentService) {
        this.studentService = studentService;
    }

    private void createStudent() {
        try {
            View.printHeader(PURPLE + BOLD + "Create Student" + RESET);
            String familyName = InputUtil.lettersAndSpacesRequired(BLUE + "Family Name 👻");
            String givenName = InputUtil.lettersAndSpacesRequired(BLUE + "Given Name 😎");
            String gender = InputUtil.genderMF();
            LocalDate dob = InputUtil.dateRequired(BLUE + "Date of Birth 📅");
            String pob = InputUtil.placeOfBirthRequired(BLUE + "Place of Birth 🐍");
            String course = InputUtil.courseRequired(BLUE + "Course 👨‍🏫");
            String studyTime = InputUtil.studyTime();
            Student student = new Student(familyName, givenName, gender, dob, pob, course, studyTime);
            int rows = studentService.create(student);
            System.out.println(RESET);
            View.printHeader(rows == 1 ? GREEN + "Student created successfully." + RESET : RED + "Could not create student." + RESET);
            InputUtil.pressEnterToContinue(CYAN + "Press Enter to Continue...!!! 😊" + RESET);
        } catch (Exception e) {
            View.printHeader("Error creating student: " + e.getMessage());
            InputUtil.pressEnterToContinue(CYAN + "Press Enter to Continue...!!! 😊" + RESET);
        }
    }

    private void listStudentsWithPagination() {
        final int PAGE_SIZE = 5;
        int totalItems = studentService.countAll();
        if (totalItems == 0) {
            View.printHeader("No students found.");
            InputUtil.pressEnterToContinue(CYAN + "Press Enter to Continue...!!!" + RESET);
            return;
        }
        int totalPages;
        int page = 1;
        while (true) {
            ConsoleFx.clearScreen();
            totalItems = studentService.countAll();
            if (totalItems == 0) {
                View.printHeader("No students found.");
                InputUtil.pressEnterToContinue(CYAN + "Press Enter to Continue...!!!" + RESET);
                return;
            }
            totalPages = (int) Math.ceil(totalItems / (double) PAGE_SIZE);
            if (page > totalPages) page = totalPages;
            View.printHeader(PURPLE + "Students (Page " + page + " / " + totalPages + ")" + RESET);
            List<Student> students = studentService.findAll(page, PAGE_SIZE);
            View.printStudents(students);
            View.print(BLUE + "\n[N] Next | [P] Previous | [G] Go to page | [0] Back\n");
            String cmd = InputUtil.textRequired("Choose" + RESET).trim().toLowerCase();
            if (cmd.equals("0")) return;
            switch (cmd) {
                case "n", "next" -> {
                    if (page < totalPages) page++;
                }
                case "p", "prev", "previous" -> {
                    if (page > 1) page--;
                }
                case "g", "go" -> page = InputUtil.numberRequired(BLUE + "Enter page", 1, totalPages);
                default -> {
                    View.print(RED + "Invalid command. Use N, P, G, or 0. ❌\n" + RESET);
                    InputUtil.pressEnterToContinue(CYAN + "Press Enter to continue...!!! 😉" + RESET);
                }
            }
        }
    }

    private void updateStudent() {
        try {
            ConsoleFx.clearScreen();
            View.printHeader(PURPLE + BOLD + "Update Student" + RESET);
            int id = InputUtil.numberRequired(BLUE + "Enter student ID", 1, 1000);
            Student old = studentService.requiredById(id);
            if (old == null) {
                View.printHeader(RED + "Student not found with ID: " + id + ". ❌" + RESET);
                InputUtil.pressEnterToContinue(CYAN + "Press Enter to continue...!!! 😉" + RESET);
                return;
            }
            View.printHeader(CYAN + BOLD + "Current Student Info" + RESET);
            View.printStudents(List.of(old));
            View.printHeader(BLUE + "Enter new values or press Enter to keep the current value." + RESET);
            String familyName = InputUtil.lettersAndSpacesOptional(BLUE + "Family Name 👻", old.getFamilyName());
            String givenName = InputUtil.lettersAndSpacesOptional(BLUE + "Given Name 😎", old.getGivenName());
            String gender = InputUtil.genderOptional(old.getGender());
            LocalDate dob = InputUtil.dateOptional(BLUE + "Date of Birth 📅", old.getDob());
            String pob = InputUtil.placeOfBirthOptional(BLUE + "Place of Birth 🐍", old.getPob());
            String course = InputUtil.courseOptional(BLUE + "Course 👨‍🏫", old.getCourse());
            String studyTime = InputUtil.studyTimeOptional(old.getStudyTime());
            Student updated = new Student(familyName, givenName, gender, dob, pob, course, studyTime);
            updated.setId((long) id);
            boolean rows = studentService.update(updated);
            View.printHeader(rows ? GREEN + "Student updated successfully." + RESET : RED + "Could not update student." + RESET);
            InputUtil.pressEnterToContinue(CYAN + "Press Enter to continue...!!! 😉" + RESET);
        } catch (Exception e) {
            View.printHeader(RED + "❌ Error updating student: " + e.getMessage() + RESET);
            InputUtil.pressEnterToContinue(CYAN + "Press Enter to continue...!!! 😉" + RESET);
        }
    }

    private void softDeleteStudent() {
        try {
            ConsoleFx.clearScreen();
            View.printHeader(PURPLE + BOLD + "Soft Delete Student" + RESET);
            int id = InputUtil.numberRequired(BLUE + "Enter Student ID", 1, 1000);
            Student student = studentService.requiredById(id);
            if (student == null) {
                View.printHeader(RED + "❌ Student not found with ID: " + id + RESET);
                InputUtil.pressEnterToContinue(CYAN + "Press Enter to continue...!!! 😉" + RESET);
                return;
            }
            View.printHeader(CYAN + BOLD + "Student To Delete" + RESET);
            View.printStudents(List.of(student));
            String confirm = InputUtil.confirmYesNo(YELLOW + "🤔 Are you sure you want to delete this student?" + RESET) ? "Yes" : "No";
            if (!confirm.equalsIgnoreCase("YES")) {
                View.printHeader(YELLOW + "Student not deleted. Cancelled!!!" + RESET);
                InputUtil.pressEnterToContinue(CYAN + "Press Enter to continue...!!! 😉" + RESET);
                return;
            }
            boolean rows = studentService.delete(id);
            View.printHeader(rows ? GREEN + "Student deleted successfully." + RESET : RED + "Could not delete student." + RESET);
            InputUtil.pressEnterToContinue(CYAN + "Press Enter to continue...!!! 😉" + RESET);
        } catch (Exception e) {
            View.printHeader(RED + "❌ Error deleting student: " + e.getMessage() + RESET);
            InputUtil.pressEnterToContinue(CYAN + "Press Enter to continue...!!! 😉" + RESET);
        }
    }

    public void start() {
        while (true) {
            ConsoleFx.clearScreen();
            View.printMainMenu();
            int choice = InputUtil.numberRequired(BLUE + "Choose", 0, 4);
            System.out.println(RESET);
            switch (choice) {
                case 1 -> createStudent();
                case 2 -> listStudentsWithPagination();
                case 3 -> updateStudent();
                case 4 -> softDeleteStudent();
                case 0 -> {
                    View.printHeader(YELLOW + "Exiting...!!!" + RESET);
                    InputUtil.pressEnterToContinue(CYAN + "Press Enter to continue...!!! 😉" + RESET);
                    return;
                }
                default -> View.printHeader("Invalid choice. Please try again.");
            }
        }
    }
}