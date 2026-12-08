
import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();
        int [] arr = new int [n];
        System.out.print("Enter the elements: ");
        for (int i = 0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter the element to count: ");
        int x = sc.nextInt();
        int count = 0;
        for (int i = 0; i<n; i++){
            if (x == arr[i]){
                count++;
            }
        }
        System.out.println("Occurrences of " + x + ": " + count);
    }
}
