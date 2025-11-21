import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int N = 0;

       
        while (true) {
            System.out.print("Enter array size (for NxN array): ");
            String input = sc.nextLine();

            try {
                N = Integer.parseInt(input);
                if (N > 0) break;
                else System.out.println("Please enter a positive integer.\n");
            } catch (Exception e) {
                System.out.println("Invalid input! Enter a valid number.\n");
            }
        }

        int[][] grid = new int[N][N];

        
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                grid[i][j] = 2 * (rand.nextInt(10) + 1);
            }
        }

        System.out.println("\nGenerated 2D array:");
        printGrid(grid, -1); 

        int X = 0;

        while (true) {
            System.out.print("\nEnter a number to highlight (even number 2–20): ");
            String input = sc.nextLine();

            try {
                X = Integer.parseInt(input);
                if (X >= 2 && X <= 20 && X % 2 == 0) break;
                else System.out.println("Please enter an EVEN number between 2 and 20.\n");
            } catch (Exception e) {
                System.out.println("Invalid input! Enter a valid number.\n");
            }
        }
        System.out.println("\nArray with " + X + " highlighted:");
        int count = printGrid(grid, X);
       
        System.out.println("\nNumber " + X + " appeared " + count + " time(s)");
    }

    
    
    public static int printGrid(int[][] grid, int highlight) {
        int N = grid.length;
        int count = 0;

        
        System.out.print("     ");
        for (int col = 0; col < N; col++) {
            System.out.printf("%02d ", col);
        }
        System.out.println();

        
        for (int i = 0; i < N; i++) {
            System.out.printf("%02d ", i); 

            for (int j = 0; j < N; j++) {
                int num = grid[i][j];

                if (num == highlight) {
                    System.out.printf("[%02d] ", num);
                    count++;
                } else {
                    System.out.printf(" %02d  ", num);
                }
            }

            System.out.println();
        }

        return count;
    }
}
