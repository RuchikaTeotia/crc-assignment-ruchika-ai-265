import java.util.Scanner;

public class TrappingRainWater {

    public static int trapWater(int arr[], int n) {

        int totalWater = 0;

        for (int i = 0; i < n; i++) {

            // Find left max
            int leftMax = arr[i];
            for (int j = 0; j <= i; j++) {
                if (arr[j] > leftMax) {
                    leftMax = arr[j];
                }
            }

            // Find right max
            int rightMax = arr[i];
            for (int j = i; j < n; j++) {
                if (arr[j] > rightMax) {
                    rightMax = arr[j];
                }
            }

            // Water at index i
            int water = Math.min(leftMax, rightMax) - arr[i];

            totalWater += water;
        }

        return totalWater;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of bars: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter heights:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int result = trapWater(arr, n);

        System.out.println("Total Trapped Water: " + result);

        sc.close();
    }
}