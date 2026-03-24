import java.util.Scanner;
public class TaskTwo {
    public static int findSum(int[] arr, int n){
        if(n<=0){return 0;}
        return findSum(arr, n - 1) + arr[n - 1];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();
        int[] numbers = new int[n];
        System.out.println("Enter array elements: ");
        for(int i = 0; i < n; i++){
            numbers[i] = sc.nextInt();
        }
        int result = findSum(numbers, n);
        double average = (double) result / n;
        System.out.println("Average of elements: " + average);
    }
}


