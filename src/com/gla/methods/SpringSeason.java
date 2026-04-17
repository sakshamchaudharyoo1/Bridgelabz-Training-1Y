public class SpringSeason {

    // Method to check if it's Spring Season
    public static boolean isSpringSeason(int month, int day) {
        // March 20 to June 20
        if ((month == 3 && day >= 20) ||
            (month == 4) ||
            (month == 5) ||
            (month == 6 && day <= 20)) {
            return true;
        }
        return false;
    }

    public static void main(String[] args) {

        // Check if inputs are provided
        if (args.length != 2) {
            System.out.println("Please provide month and day as command line arguments.");
            return;
        }

        // Convert command line arguments to integers
        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);

        // Call method
        if (isSpringSeason(month, day)) {
            System.out.println("Its a Spring Season");
        } else {
            System.out.println("Not a Spring Season");
        }
    }
}