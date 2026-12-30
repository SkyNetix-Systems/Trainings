import java.util.Scanner;

public class MovieInvoice {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the movie name:");
        String movieName = scanner.nextLine();

        System.out.println("Enter no of tickets:");
        int noOfTickets = scanner.nextInt();

        /*
        Calculate total bill
        based on the base price
        and keep it ready for invoicing
         */
        double basePrice = 4.55;
        double totalBill = basePrice * noOfTickets;

        // This is a summary of my movie ticket invoice
        System.out.println("Movie invoice:");
        System.out.println("Screening " + movieName);
        System.out.println("No of ticket: " + noOfTickets);
        System.out.println("Amount to pay: " + totalBill);
    }
}
