import java.util.Scanner;
public class TaskSix {
    public static double pow(double a, int n) {
        if (n == 0) {
            return 1;
        } else if (n < 0) {
            return 1 / pow(a, -n);
        } else {
            return a * pow(a, n - 1);
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter int a ");
        double a = in.nextDouble();
        System.out.print("Enter int n ");
        int n = in.nextInt();
        System.out.print(pow(a, n));
    }
}
