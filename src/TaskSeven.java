import java.util.Scanner;
public class TaskSeven {
    public static void reverse(int[] arr, int n) {
        if (n < 0) {
            return;
        }
        System.out.print(arr[n] + " ");
        reverse(arr, n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Reversed order: ");
        reverse(arr, n - 1);
    }    
}
