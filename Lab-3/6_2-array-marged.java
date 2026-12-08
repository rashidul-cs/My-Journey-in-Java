
import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements in first array: ");
        int n1 = sc.nextInt();
        int [] arr1 = new int [n1];
        System.out.print("Enter elements: ");
        for (int i = 0; i<n1; i++){
            arr1[i] = sc.nextInt();
        }
        System.out.print("Enter number of elements in second array: ");
        int n2 = sc.nextInt();
        int [] arr2 = new int [n2];
        System.out.print("Enter elements: ");
        for (int i = 0; i<n2; i++){
            arr2[i] = sc.nextInt();
        }
        int n = n1 + n2;
        int [] arr = new int [n];
        for (int i = 0; i<n1; i++){
            arr[i] =  arr1[i];
        }
        for (int i = 0; i<n2; i++){
            arr[n1 + i] = arr2[i];
        }
        System.out.print("Marged Array: ");
        for (int i = 0; i<n; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
