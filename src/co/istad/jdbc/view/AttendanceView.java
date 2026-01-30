package co.istad.jdbc.view;

import co.istad.jdbc.model.Attendance;
import co.istad.jdbc.model.Student;
import co.istad.jdbc.service.AttendanceService;
import co.istad.jdbc.service.StudentService;
import co.istad.jdbc.util.ConsoleFx;
import co.istad.jdbc.util.InputUtil;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.CellStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import static co.istad.jdbc.util.ConsoleColor.*;

public class AttendanceView {
    private static final CellStyle CENTER = new CellStyle(CellStyle.HorizontalAlign.center);
    private static final CellStyle LEFT = new CellStyle(CellStyle.HorizontalAlign.left);
    private final AttendanceService attendanceService;
    private final StudentService studentService;

    public AttendanceView(AttendanceService attendanceService, StudentService studentService) {
        this.attendanceService = attendanceService;
        this.studentService = studentService;
    }

    private void callAttendance() {
        try {
            ConsoleFx.clearScreen();
            View.printHeader(PURPLE + BOLD + "Attend Student" + RESET);
            LocalDate localDate = InputUtil.dateRequired(BLUE + "Attendance Date 📅");
            List<Student> students = studentService.findAll();
            if (students.isEmpty()) {
                View.printHeader(YELLOW + "No Active Student Found!!! 🤨" + RESET);
                InputUtil.pressEnterToContinue(CYAN + "Press Enter to continue...!!! 😉" + RESET);
                return;
            }
            Map<Long, Attendance> existing = attendanceService.getAttendanceByDate(localDate);
            View.printHeader(CYAN + "Date: " + localDate + " | Total Students: " + students.size() + RESET);
            for (Student student : students) {
                View.print(CYAN + "\nStudent: " + student.getFamilyName() + ", " + student.getGivenName() + " (ID = " + student.getId() + ") 📅\n" + RESET);
                Attendance old = existing.get(student.getId());
                if (old != null) {
                    View.print(GREEN + "Already marked: " + old.getStatus() + " | Remark: " + (old.getRemark() == null ? "-" : old.getRemark()) + RESET + "\n");
                }
                String statusStr = InputUtil.attendanceStatus();
                char status = statusStr.charAt(0);
                String remark = InputUtil.textOptional(BLUE + "Remark (optional) ✍️").trim();
                if (remark.isEmpty()) remark = "-";
                Attendance attendance = new Attendance();
                attendance.setStudentId(student.getId());
                attendance.setAttendanceDate(localDate);
                attendance.setStatus(status);
                attendance.setRemark(remark);
                boolean ok = attendanceService.saveAttendance(student.getId(), localDate, status, remark);
                View.print(ok ? GREEN + "Successfully marked attendance ✅" + RESET : RED + "Failed to mark attendance ❌" + RESET);
            }
            System.out.println();
            View.printHeader(GREEN + "Attendance completed for date: " + localDate + RESET);
            InputUtil.pressEnterToContinue(CYAN + "Press Enter to continue...!!! 😉" + RESET);
        } catch (Exception e) {
            View.printHeader(RED + "❌ Error attending student: " + e.getMessage() + RESET);
            InputUtil.pressEnterToContinue(CYAN + "Press Enter to continue...!!! 😉" + RESET);
        }
    }

    private <T> List<T> paginate(List<T> items, int page, int size) {
        if (page < 1) page = 1;
        if (size < 1) size = 10;
        int from = (page - 1) * size;
        if (from >= items.size()) return List.of();
        int to = Math.min(from + size, items.size());
        return items.subList(from, to);
    }

    private void viewAttendanceByDate() {
        final int PAGE_SIZE = 5;
        try {
            ConsoleFx.clearScreen();
            View.printHeader(PURPLE + BOLD + "View Attendance By Date" + RESET);
            LocalDate localDate = InputUtil.dateRequired(BLUE + "Attendance Date 📅");
            Map<Long, Attendance> attendanceMap = attendanceService.getAttendanceByDate(localDate);
            if (attendanceMap.isEmpty()) {
                View.printHeader(YELLOW + "No attendance found for date: " + localDate + RESET);
                InputUtil.pressEnterToContinue(CYAN + "Press Enter to continue...!!! 😉" + RESET);
                return;
            }
            List<Student> students = studentService.findAll();
            List<Object[]> rows = new java.util.ArrayList<>();
            for (Student s : students) {
                Attendance a = attendanceMap.get(s.getId());
                if (a == null) continue;
                String name = s.getFamilyName() + ", " + s.getGivenName();
                String status = String.valueOf(a.getStatus());
                String remark = (a.getRemark() == null || a.getRemark().isBlank()) ? "-" : a.getRemark();
                rows.add(new Object[]{s.getId(), name, status, remark});
            }
            if (rows.isEmpty()) {
                View.printHeader(YELLOW + "No attendance rows for date: " + localDate + RESET);
                InputUtil.pressEnterToContinue(CYAN + "Press Enter to continue...!!! 😉" + RESET);
                return;
            }
            int page = 1;
            while (true) {
                ConsoleFx.clearScreen();
                int totalItems = rows.size();
                int totalPages = (int) Math.ceil(totalItems / (double) PAGE_SIZE);
                if (page > totalPages) page = totalPages;
                View.printHeader(CYAN + "Attendance: " + localDate + " (Page " + page + " / " + totalPages + ")" + RESET);
                List<Object[]> pageRows = paginate(rows, page, PAGE_SIZE);
                Table table = new Table(4, org.nocrala.tools.texttablefmt.BorderStyle.UNICODE_ROUND_BOX_WIDE);
                table.setColumnWidth(0, 6, 10);    // ID
                table.setColumnWidth(1, 30, 60);   // Name
                table.setColumnWidth(2, 8, 10);    // Status
                table.setColumnWidth(3, 30, 80);   // Remark
                CellStyle CENTER = new CellStyle(org.nocrala.tools.texttablefmt.CellStyle.HorizontalAlign.center);
                CellStyle LEFT = new CellStyle(org.nocrala.tools.texttablefmt.CellStyle.HorizontalAlign.left);
                table.addCell(CYAN + BOLD + "ID" + RESET, CENTER);
                table.addCell(CYAN + BOLD + "Student" + RESET, CENTER);
                table.addCell(CYAN + BOLD + "Status" + RESET, CENTER);
                table.addCell(CYAN + BOLD + "Remark" + RESET, CENTER);
                for (Object[] r : pageRows) {
                    table.addCell(BLUE + r[0], CENTER);
                    table.addCell(BLUE + r[1], LEFT);
                    table.addCell(BLUE + r[2], CENTER);
                    table.addCell(BLUE + r[3], LEFT);
                }
                System.out.println(table.render());
                View.print(BLUE + "\n[N] Next | [P] Previous | [G] Go to page | [0] Back\n" + RESET);
                String cmd = InputUtil.textRequired(BLUE + "Choose 😭" + RESET).trim().toLowerCase();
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

        } catch (Exception e) {
            View.printHeader(RED + "❌ Error viewing attendance: " + e.getMessage() + RESET);
            InputUtil.pressEnterToContinue(CYAN + "Press Enter to continue...!!! 😉" + RESET);
        }
    }

    public void start() {
        while (true) {
            ConsoleFx.clearScreen();
            Table table = new Table(1, BorderStyle.UNICODE_ROUND_BOX_WIDE);
            table.setColumnWidth(0, 60, 120);
            table.addCell(CYAN + BOLD + "Attendance Menu" + RESET, CENTER);
            table.addCell(RED + "0) Exit" + RESET, LEFT);
            table.addCell(GREEN + "1) Call Attendance" + RESET, LEFT);
            table.addCell(GREEN + "2) View Attendance By Date" + RESET, LEFT);
            System.out.println(table.render());
            View.println(CYAN + "----------------------------------------------------------------" + RESET);
            int choice = InputUtil.numberRequired(BLUE + "Choose", 0, 2);
            switch (choice) {
                case 0 -> {
                    View.printHeader(YELLOW + "Exiting...!!!" + RESET);
                    InputUtil.pressEnterToContinue(CYAN + "Press Enter to continue...!!! 😉" + RESET);
                    return;
                }
                case 1 -> callAttendance();
                case 2 -> viewAttendanceByDate();
                default -> View.printHeader(RED + "Invalid choice. Please try again. ❌" + RESET);
            }
        }
    }
}
