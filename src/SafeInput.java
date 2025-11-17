import java.util.Scanner;
import java.util.regex.Pattern;

public class SafeInput {
    private static Scanner pipe = new Scanner(System.in);

    public static String getRegExString(String prompt, String regEx) {
        String retString = "";
        boolean valid = false;

        while (!valid) {
            System.out.print(prompt + ": ");
            retString = pipe.nextLine();

            if (Pattern.matches(regEx, retString)) {
                valid = true;
            } else {
                System.out.println("Invalid input. Please try again.");
            }
        }

        return retString;
    }

    public static int getRangedInt(String prompt, int low, int high) {
        int retInt = 0;
        boolean valid = false;

        while (!valid) {
            System.out.print(prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextInt()) {
                retInt = pipe.nextInt();
                pipe.nextLine();

                if (retInt >= low && retInt <= high) {
                    valid = true;
                } else {
                    System.out.println("Input out of range. Please try again.");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                pipe.nextLine();
            }
        }

        return retInt;
    }

    public static String getNonZeroLenString(String prompt) {
        String retString = "";
        boolean valid = false;

        while (!valid) {
            System.out.print(prompt + ": ");
            retString = pipe.nextLine();

            if (retString.length() > 0) {
                valid = true;
            } else {
                System.out.println("Input cannot be empty. Please try again.");
            }
        }

        return retString;
    }

    public static boolean getYNConfirm(String prompt) {
        String response = getRegExString(prompt + " (Y/N)", "[YyNn]");
        return response.equalsIgnoreCase("Y");
    }
}