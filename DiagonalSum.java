// To find the Sum of the Diagonal
import java.util.*;

public class DiagonalSum 
     {
           public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] + arr[j] == k && i != j) {
                    System.out.println(arr[i] + " " + arr[j]);
                }
            }
        }
    }
}
       
     


    

