
// given N array elements , count no of equilibrium index.
// an index is said to be equilibrium index if 
// sum of all elements left of ith index= sum of all elements right of ith index
// e.g [-7,1,5,2,-4,3,0]

import java.util.Scanner;



public class Equilibrium {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int totalSum = 0;
        for (int num : arr) {
            totalSum += num;
        }

        
        int leftSum = 0;
        int count = 0;

        for (int i = 0; i < n; i++) {
            int rightSum = totalSum - leftSum - arr[i];

            if (leftSum == rightSum) {
                count++;
            }

            leftSum += arr[i];
        }

        System.out.println(count);

      
    }
}
    
