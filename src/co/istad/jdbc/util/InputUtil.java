package co.istad.jdbc.util;

import co.istad.jdbc.view.View;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

import static co.istad.jdbc.util.ConsoleColor.*;

public class InputUtil {
    private static final Scanner INPUT = new Scanner(System.in);
    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private InputUtil() {
    }

    private static String read(String label) {
        View.print(label + BLUE + " -> " + RESET);
        return INPUT.nextLine().trim();
    }

    private static void error(String message) {
        View.print(RED + "Invalid input: " + message + "\n" + RESET);
    }

    public static String textRequired(String label) {
        while (true) {
            String input = read(label);
            if (!input.isEmpty()) {
                return input;
            }
            View.print(RED + "Required. Please enter again. ❌\n" + RESET);
        }
    }

    public static String textOptional(String label) {
        return read(label + " (Enter to skip = keep current value)");
    }

    public static String lettersAndSpacesRequired(String label) {
        while (true) {
            String input = textRequired(label);
            input = input.replaceAll("\\s+", " ").trim();
            if (input.matches("[\\p{L} ]+") && input.replace(" ", "").length() >= 2) return input;
            error("Letters and spaces only (Khmer/English). Example: Piseth Mao ❌");
        }
    }

    public static String lettersAndSpacesOptional(String label, String currentValue) {
        while (true) {
            String input = textOptional(label);
            if (input.isEmpty()) {
                return currentValue;
            }
            input = input.replaceAll("\\s+", " ").trim();
            if (input.matches("[\\p{L} ]+") && input.replace(" ", "").length() >= 2) return input;
            error("Letters and spaces only (Khmer/English). Example: Piseth Mao ❌");
        }
    }

    public static int numberRequired(String label) {
        while (true) {
            String input = read(label);
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException ignored) {
                error("Number only. ❌");
            }
        }
    }

    public static int numberRequired(String label, int min, int max) {
        while (true) {
            int number = numberRequired(label + " (" + min + "-" + max + ") 🤥");
            if (number >= min && number <= max) return number;
            error(YELLOW + "Number must be between " + min + " and " + max + ". ⚠️" + RESET);
        }
    }

    public static boolean confirmYesNo(String label) {
        while (true) {
            String input = read(label + YELLOW + " (y/n)").toLowerCase();
            if (input.equals("y") || input.equals("yes")) return true;
            if (input.equals("n") || input.equals("no")) return false;
            error("Please type y/yes or n/no. ❌");
        }
    }

    public static LocalDate dateRequired(String label) {
        LocalDate today = LocalDate.now();
        while (true) {
            String input = read(label + " (yyyy-MM-dd)");
            try {
                LocalDate date = LocalDate.parse(input, DATE_FMT);
                if (date.isAfter(today)) {
                    error("Date cannot be after today (" + today + "). ❌");
                    continue;
                }
                LocalDate min = LocalDate.of(1900, 1, 1);
                if (date.isBefore(min)) {
                    error("Date is too old. Must be on/after " + min + ". ❌");
                    continue;
                }
                return date;
            } catch (DateTimeParseException ignored) {
                error("Format must be yyyy-MM-dd (e.g., 2026-01-22). ❌");
            }
        }
    }

    public static LocalDate dateOptional(String label, LocalDate currentDate) {
        LocalDate today = LocalDate.now();
        LocalDate min = LocalDate.of(1900, 1, 1);
        while (true) {
            String input = read(label + " (yyyy-MM-dd) (Enter to skip = keep current value)");
            if (input.isEmpty()) {
                return currentDate;
            }
            try {
                LocalDate date = LocalDate.parse(input, DATE_FMT);
                if (date.isAfter(today)) {
                    error("Date cannot be after today (" + today + "). ❌");
                    continue;
                }
                if (date.isBefore(min)) {
                    error("Date is too old. Must be on/after " + min + ". ❌");
                    continue;
                }
                return date;
            } catch (DateTimeParseException ignored) {
                error("Format must be yyyy-MM-dd (e.g., 2026-01-22). ❌");
            }
        }
    }

    public static String genderMF() {
        while (true) {
            String input = read(BLUE + "Gender (M/F) 🫡").toUpperCase();
            if (input.equals("M") || input.equals("F")) return input;
            error("Only M or F are allowed. ❌");
        }
    }

    public static String genderOptional(String currentGender) {
        while (true) {
            String input = read(BLUE + "Gender (M/F) 🫡 (Enter = keep current)").trim().toUpperCase();
            if (input.isEmpty()) return currentGender;
            if (input.equals("M") || input.equals("F")) {
                return input;
            }
            error("Only M or F are allowed. ❌");
        }
    }

    public static String studyTime() {
        View.print(BLUE + "Study Time:\n");
        View.print("1) Morning    2) Afternoon    3) Evening\n");
        int choice = numberRequired(BLUE + "Choose study time", 1, 3);
        return switch (choice) {
            case 1 -> "Morning";
            case 2 -> "Afternoon";
            default -> "Evening";
        };
    }

    public static String studyTimeOptional(String currentValue) {
        while (true) {
            View.print(BLUE + "Study Time:\n");
            View.print("1) Morning     2) Afternoon     3) Evening\n");
            String input = read(BLUE + "Choose study time (1-3) (Enter = keep current)");
            if (input.isEmpty()) return currentValue;
            try {
                int choice = Integer.parseInt(input);
                return switch (choice) {
                    case 1 -> "Morning";
                    case 2 -> "Afternoon";
                    case 3 -> "Evening";
                    default -> {
                        error("Please chose 1, 2 or 3. ❌");
                        yield null;
                    }
                };
            } catch (NumberFormatException e) {
                error("Please enter a number (1-3) or press Enter to keep current value. ❌");
            }
        }
    }

    public static String attendanceStatus() {
        while (true) {
            String input = read(BLUE + "Attendance Status (C=Come, A=Absence, P=Permission, L=Late) 👨‍🏫" + RESET).toUpperCase();
            if (input.equals("C") || input.equals("A") || input.equals("P") || input.equals("L")) return input;
            error("Only C, A, P, L are allowed.");
        }
    }

    public static String placeOfBirthRequired(String label) {
        while (true) {
            String input = textRequired(label);
            input = input.replaceAll("\\s+", " ").trim();
            boolean validChars = input.matches("[\\p{L} ,.'\\-]+");
            boolean hasLetters = input.matches(".*\\p{L}+.*");
            if (validChars && hasLetters) {
                return input;
            }
            error("Place of birth must contain letters only. Allowed characters: Khmer, English, comma, dot, hyphen. ❌");
        }
    }

    public static String placeOfBirthOptional(String label, String currentValue) {
        while (true) {
            String input = read(label + " (Enter to skip = keep current value)");
            if (input.isEmpty()) {
                return currentValue;
            }
            input = input.replaceAll("\\s+", " ").trim();
            boolean validChars = input.matches("[\\p{L} ,.'\\-]+");
            boolean hasLetters = input.matches(".*\\p{L}+.*");
            if (validChars && hasLetters) {
                return input;
            }
            error("Place of birth must contain letters only. Allowed characters: Khmer, English, comma, dot, hyphen. ❌");
        }
    }

    public static String courseRequired(String label) {
        while (true) {
            String input = textRequired(label);
            input = input.replaceAll("\\s+", " ").trim();
            boolean validChars = input.matches("[\\p{L}0-9 ,.'\\-()/]+");
            boolean hasLetters = input.matches(".*\\p{L}+.*");
            if (validChars && hasLetters) {
                return input;
            }
            error("Place of birth must contain letters only. Allowed characters: Khmer, English, comma, dot, hyphen. ❌");
        }
    }

    public static String courseOptional(String label, String currentValue) {
        while (true) {
            String input = read(label + "Enter to skip = keep current value)");
            if (input.isEmpty()) {
                return currentValue;
            }
            input = input.replaceAll("\\s+", " ").trim();
            boolean validChars = input.matches("[\\p{L}0-9 ,.'\\-()/]+");
            boolean hasLetters = input.matches(".*\\p{L}+.*");
            if (validChars && hasLetters) {
                return input;
            }
            error("Place of birth must contain letters only. Allowed characters: Khmer, English, comma, dot, hyphen. ❌");
        }
    }

    public static void pressEnterToContinue(String label) {
        View.print(label);
        INPUT.nextLine();
    }
}
