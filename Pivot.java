// Q- given an array of integers num calculate the pivot index of this array. The pivot index is the index where the sum of all the numbers Strictly to the left of the index equals to the sum of number strictly to the index right .
// if the index  on left edge of the array then the left sum is 0 because there are no elemnts to the left .This also apply to the right edge of the array return the left most pivot index ,if no such index exist return -1
import java.util.*;

public class Pivot {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int total = 0;
        for (int i = 0; i < n; i++) {
            total += arr[i];
        }

        int left = 0;

        for (int i = 0; i < n; i++) {
            int right = total - left - arr[i];

            if (left == right) {
                System.out.println(i);
                return;
            }

            left += arr[i];
        }

        System.out.println("-1");
    }
}
