package co.istad.jdbc.view;

import co.istad.jdbc.model.Student;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.CellStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.util.List;

import static co.istad.jdbc.util.ConsoleColor.*;

public class View {
    private static final CellStyle CENTER = new CellStyle(CellStyle.HorizontalAlign.center);
    private static final CellStyle LEFT = new CellStyle(CellStyle.HorizontalAlign.left);

    public static void print(String message) {
        System.out.print(message);
    }

    public static void println(String message) {
        System.out.println(message);
    }

    public static void printHeader(String message) {
        Table table = new Table(1, BorderStyle.UNICODE_ROUND_BOX_WIDE);
        table.setColumnWidth(0, 60, 120);
        table.addCell(message, CENTER);
        println(table.render());
        println(CYAN + BOLD + "----------------------------------------------------------------" + RESET);
        System.out.println();
    }

    public static void printMainMenu() {
        Table table = new Table(1, BorderStyle.UNICODE_ROUND_BOX_WIDE);
        table.setColumnWidth(0, 60, 120);
        table.addCell(GREEN + BOLD + "Student Attendance & Leave System" + RESET, CENTER);
        table.addCell(PURPLE + BOLD + "1) Create Student" + RESET, LEFT);
        table.addCell(PURPLE + BOLD + "2) List Students (Pagination)" + RESET, LEFT);
        table.addCell(PURPLE + BOLD + "3) Update Student" + RESET, LEFT);
        table.addCell(PURPLE + BOLD + "4) Delete Student" + RESET, LEFT);
        table.addCell(PURPLE + BOLD + "0) Exit" + RESET, LEFT);
        println(table.render());
        println(CYAN + BOLD + "----------------------------------------------------------------" + RESET);
        System.out.println();
    }

    private static String safe(Object v) {
        return v == null ? "-" : v.toString();
    }

    public static void printStudents(List<Student> students) {
        if (students == null || students.isEmpty()) {
            print("No students found.");
            return;
        }
        Table table = new Table(8, BorderStyle.UNICODE_ROUND_BOX_WIDE);
        table.setColumnWidth(0, 5, 10);
        table.setColumnWidth(1, 14, 25);
        table.setColumnWidth(2, 14, 25);
        table.setColumnWidth(3, 6, 10);
        table.setColumnWidth(4, 12, 15);
        table.setColumnWidth(5, 14, 25);
        table.setColumnWidth(6, 14, 25);
        table.setColumnWidth(7, 12, 15);
        table.addCell(PURPLE + BOLD + "ID", CENTER);
        table.addCell(PURPLE + BOLD + "FAMILY NAME", CENTER);
        table.addCell(PURPLE + BOLD + "GIVEN NAME", CENTER);
        table.addCell(PURPLE + BOLD + "GENDER", CENTER);
        table.addCell(PURPLE + BOLD + "DATE OF BIRTH", CENTER);
        table.addCell(PURPLE + BOLD + "PLACE OF BIRTH", CENTER);
        table.addCell(PURPLE + BOLD + "COURSE", CENTER);
        table.addCell(PURPLE + BOLD + "STUDY TIME" + RESET, CENTER);
        for (Student s : students) {
            table.addCell(BLUE + s.getId(), CENTER);
            table.addCell(BLUE + safe(s.getFamilyName()), LEFT);
            table.addCell(BLUE + safe(s.getGivenName()), LEFT);
            table.addCell(BLUE + safe(s.getGender()), CENTER);
            String dob = s.getDob() == null ? "-" : s.getDob().toString();
            table.addCell(BLUE + dob, CENTER);
            table.addCell(BLUE + safe(s.getPob()), LEFT);
            table.addCell(BLUE + safe(s.getCourse()), LEFT);
            table.addCell(BLUE + safe(s.getStudyTime()) + RESET, CENTER);
        }
        println(table.render());
        println(CYAN + BOLD + "--------------------------------------------------------------------------------------------------------------------------------" + RESET);
        System.out.println();
    }
}
