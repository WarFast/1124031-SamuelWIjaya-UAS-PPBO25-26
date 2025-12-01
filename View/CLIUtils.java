package View;
import java.util.Scanner;

public class CLIUtils {
    private static Scanner scanner;

    static {
        scanner = new Scanner(System.in);
    }

    public static int getInt() {
        return scanner.nextInt();
    }

    public static double getDouble() {
        return scanner.nextDouble();
    }

    public static boolean getBoolean() {
        return scanner.nextBoolean();
    }
}
