
import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();
        int [] arr = new int [n];
        System.out.print("Enter the element: ");
        for (int i = 0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        boolean check = true;
        for (int i = 0; i<n-1; i++){
            if (arr[i] > arr[i+1]){
                check = false;
                break;
            }
        }
        if (check == true){
            System.out.println("Array is sorted");
        } else {
            System.out.println("Array is not sorted");
        }
    }
}
