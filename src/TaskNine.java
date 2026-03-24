import java.util.Scanner;
public class TaskNine {
    public static int count(String s, int n) {
        if (n == s.length()) {
            return 0;
        } else {
            return 1 + count(s, n + 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String s = sc.nextLine();
        System.out.println(count(s, 0));
    }
}
