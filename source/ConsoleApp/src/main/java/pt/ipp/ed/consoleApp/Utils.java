package pt.ipp.ed.consoleApp;

import java.util.Scanner;

public class Utils {
    public static String getString(String label) {
        Scanner scanner = new Scanner(System.in);

        System.out.println(label);
        return scanner.next();
    }

    public static int getInteger(String label) {
        Scanner scanner = new Scanner(System.in);

        System.out.println(label);

        while (true) {
            try {
                return scanner.nextInt();
            } catch (Exception ignore) {
            }
        }
    }

    public static double getDouble(String label) {
        Scanner scanner = new Scanner(System.in);

        System.out.println(label);

        while (true) {
            try {
                return scanner.nextDouble();
            } catch (Exception ignore) {
            }
        }
    }

    public static boolean getBoolean(String label) {
        Scanner scanner = new Scanner(System.in);

        System.out.println(label);
        System.out.println("0 - No");
        System.out.println("1 - Yes");

        while (true) {
            int option = scanner.nextInt();

            if (option == 0) {
                return false;
            } else if (option == 1) {
                return true;
            }

            System.out.println("Invalid option given!");
        }
    }
}
