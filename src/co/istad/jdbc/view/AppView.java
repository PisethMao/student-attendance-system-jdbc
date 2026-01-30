package co.istad.jdbc.view;

import co.istad.jdbc.util.ConsoleFx;
import co.istad.jdbc.util.InputUtil;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.CellStyle;
import org.nocrala.tools.texttablefmt.Table;

import static co.istad.jdbc.util.ConsoleColor.*;

public class AppView {
    private static final CellStyle CENTER = new CellStyle(CellStyle.HorizontalAlign.center);
    private static final CellStyle LEFT = new CellStyle(CellStyle.HorizontalAlign.left);
    private final StudentView studentView;
    private final AttendanceView attendanceView;

    public AppView(StudentView studentView, AttendanceView attendanceView) {
        this.studentView = studentView;
        this.attendanceView = attendanceView;
    }

    public void start() {

        while (true) {
            ConsoleFx.clearScreen();
            BannerView.printBanner();
            Table table = new Table(1, BorderStyle.UNICODE_ROUND_BOX_WIDE);
            table.setColumnWidth(0, 60, 120);
            table.addCell(GREEN + BOLD + "Student Attendance and Leave System" + RESET, CENTER);
            table.addCell(GREEN + "1) Student Management" + RESET, LEFT);
            table.addCell(GREEN + "2) Attendance Management" + RESET, LEFT);
            table.addCell(GREEN + "0) Exit" + RESET, LEFT);
            System.out.println(table.render());
            View.println(CYAN + BOLD + "----------------------------------------------------------------" + RESET);
            int choice = InputUtil.numberRequired(BLUE + "Choose", 0, 2);
            System.out.println(RESET);
            switch (choice) {
                case 1 -> studentView.start();
                case 2 -> attendanceView.start();
                case 0 -> {
                    View.printHeader(YELLOW + "Exiting...!!!" + RESET);
                    return;
                }
            }
        }
    }
}
