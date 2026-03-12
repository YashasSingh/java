import java.util.Scanner;
import java.io.FileNotFoundException;

public class TheatorClient {
    public static void main(String[] args) {
        try {
            Theater myTheater = new Theater("seats.txt");
            Scanner console = new Scanner(System.in);
            int userChoice = 0;

            System.out.println("--- THEATER TICKETING SYSTEM ---");
            System.out.println(myTheater.toString());

            while (userChoice != 7) {
                displayMenu();
                
                System.out.print("Enter your choice: ");
                if (console.hasNextInt()) {
                    userChoice = console.nextInt();
                } else {
                    System.out.println("Input error: Please enter a numeric value.");
                    console.next();
                    continue;
                }

                if (userChoice == 1) {
                    handleTicketPurchase(console, myTheater);
                } else if (userChoice == 2) {
                    System.out.printf("Total value of tickets sold: $%.2f\n", myTheater.getTotalSold());
                } else if (userChoice == 3) {
                    System.out.println("Total quantity of tickets sold: " + myTheater.getNumSeatsTaken());
                } else if (userChoice == 4) {
                    for (int i = 0; i < 15; i++) {
                        int available = 30 - myTheater.getNumSeatsTakenInRow(i);
                        System.out.println("Row " + (i + 1) + " available seats: " + available);
                    }
                } else if (userChoice == 5) {
                    int totalCapacity = 450;
                    int takenCount = myTheater.getNumSeatsTaken();
                    System.out.println("Total seats available in auditorium: " + (totalCapacity - takenCount));
                } else if (userChoice == 6) {
                    System.out.println(myTheater.toString());
                } else if (userChoice == 7) {
                    System.out.println("Exiting. Thank you.");
                } else {
                    System.out.println("Invalid selection. Please choose 1-7.");
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Initialization Error: The file 'seats.txt' was not found.");
        }
    }

    private static void handleTicketPurchase(Scanner sc, Theater t) {
        int rowInput = 0;
        while (rowInput != -1) {
            System.out.print("Enter row (1-15) or -1 to finish purchasing: ");
            if (sc.hasNextInt()) {
                rowInput = sc.nextInt();
            } else {
                System.out.println("Error: Row must be a number.");
                sc.next();
                continue;
            }

            if (rowInput == -1) {
                System.out.printf("Total sales recorded for this session: $%.2f\n", t.getTotalSold());
                break; 
            }

            if (rowInput < 1 || rowInput > 15) {
                System.out.println("Error: That row number does not exist.");
            } else {
                System.out.print("Enter seat letter (A-Z, a-d): ");
                String input = sc.next();
                char seatLetter = input.charAt(0);
                
                int column = getColumnFromLetter(seatLetter);

                if (column == -1) {
                    System.out.println("Error: Invalid seat selection.");
                } else {
                    if (t.isTaken(rowInput - 1, column)) {
                        System.out.println("Error: This seat has already been sold.");
                    } else {
                        t.buySeat(rowInput - 1, column);
                        System.out.println("Purchase successful for Seat " + rowInput + seatLetter + ".");
                    }
                }
            }
        }
    }
//i used google for this, didnt know how to get all letters to work with boleans
    private static int getColumnFromLetter(char c) {
        if (c >= 'A' && c <= 'Z') {
            return (int)c - (int)'A';
        } else if (c >= 'a' && c <= 'd') {
            return ((int)c - (int)'a') + 26;
        } else {
            return -1; 
        }
    }

    private static void displayMenu() {
        System.out.println("\n--- MENU OPTIONS ---");
        System.out.println("(1) Purchase tickets");
        System.out.println("(2) Display total sales ($)");
        System.out.println("(3) Display total tickets sold");
        System.out.println("(4) Display row availability");
        System.out.println("(5) Display auditorium availability");
        System.out.println("(6) Display seating chart");
        System.out.println("(7) Exit");
    }
}