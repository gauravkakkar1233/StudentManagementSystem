package utils;

/**
 * Utility class for console operations
 */
public class ConsoleUtils {
    
    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
    
    public static void printHeader(String title) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println(centerText(title, 50));
        System.out.println("=".repeat(50));
    }
    
    public static void printSeparator() {
        System.out.println("-".repeat(50));
    }
    
    public static String centerText(String text, int width) {
        int padding = (width - text.length()) / 2;
        return " ".repeat(Math.max(0, padding)) + text;
    }
    
    public static void pause() {
        System.out.print("\nPress Enter to continue...");
        try {
            System.in.read();
        } catch (Exception e) {
            // Ignore
        }
    }
}