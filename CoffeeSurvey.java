import java.util.Scanner;

public class CoffeeSurvey {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] questions = {
            "dark roast coffee",
            "medium roast coffee",
            "light roast coffee",
            "french vanilla coffee",
            "caramel coffee"
        };
        int[] ratings = new int[5];
        int sum = 0;

        for (int i = 0; i < 5; i++) {
            while (true) {
                System.out.print("Rate " + questions[i] + " (1-5): ");
                try {
                    int r = Integer.parseInt(sc.nextLine());
                    if (r < 1 || r > 5) {
                        System.out.println("Please enter 1 to 5.");
                        continue;
                    }
                    ratings[i] = r;
                    sum += r;
                    break;
                } catch (Exception e) {
                    System.out.println("Invalid input. Enter a number 1-5.");
                }
            }
        }

        System.out.println("\nRatings as stars:");
        for (int r : ratings) {
            for (int j = 0; j < r; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        double avg = (double) sum / 5;
        System.out.println("\nYour average rating is " + avg);
        sc.close();
    }
}
