
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Theater {
    private final int ROWS = 15;
    private final int COLS = 30;
    private boolean[][] seats; // true = taken (*), false = available (#)
    private double[] rowPrices;

    public Theater(String fileName) throws FileNotFoundException {
        seats = new boolean[ROWS][COLS];
        rowPrices = new double[ROWS];
        
        File file = new File(fileName);
        Scanner fileScanner = new Scanner(file);
        
        int i = 0;
        while (fileScanner.hasNextDouble() && i < ROWS) {
            rowPrices[i] = fileScanner.nextDouble();
            i++;
        }   
        fileScanner.close();
    }

    public void buySeat(int r, int c) {
        if (r >= 0 && r < ROWS && c >= 0 && c < COLS) {
            seats[r][c] = true;
        }
    }

    public boolean isTaken(int r, int c) {
        return seats[r][c];
    }

    public int getNumSeatsTaken() {
        int count = 0;
        for (boolean[] row : seats) {
            for (boolean seat : row) {
                if (seat) count++;
            }
        }
        return count;
    }

    public int getNumSeatsTakenInRow(int r) {
        int count = 0;
        for (int c = 0; c < COLS; c++) {
            if (seats[r][c]) count++;
        }
        return count;
    }

    public double getTotalSold() {
        double total = 0;
        for (int r = 0; r < ROWS; r++) {
            total += getNumSeatsTakenInRow(r) * rowPrices[r];
        }
        return total;
    }


    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("         Seats\n");
        sb.append("         ABCDEFGHIJKLMNOPQRSTUVWXYZabcd\n");
        
        for (int r = 0; r < ROWS; r++) {
            sb.append(String.format("Row %-5d", (r + 1)));
            for (int c = 0; c < COLS; c++) {
                sb.append(seats[r][c] ? "*" : "#");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}