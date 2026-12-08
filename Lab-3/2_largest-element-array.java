
import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();
        int [] arr = new int [n];
        int max = arr[0];
        System.out.print("Enter the elements: ");
        for (int i = 0; i<n; i++){
            arr[i] = sc.nextInt();
            if (arr[i] > max){
                max = arr[i];
            }
        }
        System.out.println("Largest Element: " + max);
    }
}
