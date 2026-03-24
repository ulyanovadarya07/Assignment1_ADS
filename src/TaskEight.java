import java.util.Scanner;
public class TaskEight {
    public static String allDigits(String s, int n) {
        if (n == s.length()) {
            return "Yes";
        } else if (!Character.isDigit(s.charAt(n))) {
            return "No";
        } else {
            return allDigits(s, n + 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String s = sc.nextLine();
        System.out.println(allDigits(s, 0));
    }
}

