// Q-  Given an integer a size n , in one second you can increase  the value of one element by 1 . Find the minimum time in seconds  to make all the elements of an array equal.
// step1 - to minimise the time ,make all elements Equal to the maximum element in the array.
// find max element in the array
// for every element calculate how much it need to be increase to reach the maximum 
// sum all those differences 


import java.util.Scanner;

public class Time {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size:");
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

        int time = 0;

        for (int i = 0; i < n; i++) {
            time = time + (max - arr[i]);
        }

        System.out.println("Minimum time = " + time);
    }
}
