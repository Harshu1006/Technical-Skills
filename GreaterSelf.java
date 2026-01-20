import java.util.Scanner;

public class GreaterSelf {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size of Array:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int max = arr[0];
        for (int i = 1; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        int count = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] != max) {
                count++;
            }
        }

        System.out.println("number of greater than itself are: " + count);
    }
}

// observation :For every max element there won't be any element greater than itself.
// Step 1 - iterste and find the max element
// step -2  iterate and get the no of elements that are not equal to max.
//Step 3 = Increament the count for every element not equal to max.
