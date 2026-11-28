import java.util.Arrays;
import java.util.Scanner;

public class ArrayStats {

    static double sum(double[] a) {
        double total = 0;
        for (double x : a) total += x;
        return total;
    }

    static double average(double[] a) {
        return sum(a) / a.length;
    }

    static double largest(double[] a) {
        double max = a[0];
        for (double x : a) if (x > max) max = x;
        return max;
    }

    static double smallest(double[] a) {
        double min = a[0];
        for (double x : a) if (x < min) min = x;
        return min;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("How many numbers? ");
        int n = in.nextInt();

        if (n <= 0) {
            System.out.println("The list is empty.");
            return;
        }

        double[] nums = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            nums[i] = in.nextDouble();
        }

        System.out.printf("%-10s %10.2f%n", "Sum:", sum(nums));
        System.out.printf("%-10s %10.2f%n", "Average:", average(nums));
        System.out.printf("%-10s %10.2f%n", "Largest:", largest(nums));
        System.out.printf("%-10s %10.2f%n", "Smallest:", smallest(nums));

        Arrays.sort(nums);
        System.out.println("Sorted:");
        for (double x : nums) {
            System.out.printf("%10.2f%n", x);
        }
    }
}