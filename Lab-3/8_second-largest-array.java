
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();

        if (n < 2) {
            System.out.println("Second largest element does not exist.");
            sc.close();
            return;
        }

        int[] arr = new int[n];
        System.out.print("Enter the elements of array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int max = Integer.MIN_VALUE;
        int s_max = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            if (arr[i] > max) {
                s_max = max;
                max = arr[i];
            } else if (arr[i] > s_max && arr[i] != max) {
                s_max = arr[i];
            }
        }

        if (s_max == Integer.MIN_VALUE) {
            System.out.println("No second largest element (all elements may be equal).");
        } else {
            System.out.println("Second largest element: " + s_max);
        }

        sc.close();
    }
}
