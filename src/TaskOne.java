import java.util.Scanner;
public class TaskOne {
    static void printDigits(int n){
        if(n == 0){
            return;
        }
        printDigits(n / 10);
        int res = n % 10;
        System.out.println(res);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        printDigits(n);
    }
}




