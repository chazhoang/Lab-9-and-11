import java.io.*;
import java.util.*;
/**
 * The SalesAnalysis class reads weekly sales data from a text file, 
 * totals each week’s sales, and stores the results in an array. 
 * It then calculates and prints weekly totals, average daily sales, 
 * overall monthly totals, and identifies which week had the highest and lowest sales.
 *
 * @author Chaz Hoang
 * @version v1.0
 * @since 5/10/26
 */

public class SalesAnalysis {

    public static final int WEEKS_IN_MONTH = 4;

    private double[] weeklyTotal;
    private String inputFile;
    private int lineNumber = 0;

    public SalesAnalysis(String fileName) {
        inputFile = fileName;
        weeklyTotal = new double[WEEKS_IN_MONTH];
    }

    public void processFile() throws IOException {
        File f = new File(inputFile);
        Scanner sc = new Scanner(f);

        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            String[] arr = line.split(",");
            setArrayElement(arr);
        }

        sc.close();
    }

    private void setArrayElement(String[] inArray) {
        double total = 0;

        for (String s : inArray) {
            total += Double.parseDouble(s);
        }

        weeklyTotal[lineNumber] = total;
        lineNumber++;
    }

    public void writeOutput() {
        double totalSales = 0;
        double min = weeklyTotal[0];
        double max = weeklyTotal[0];
        int minWeek = 0;
        int maxWeek = 0;

        for (int i = 0; i < weeklyTotal.length; i++) {
            double weekSales = weeklyTotal[i];
            totalSales += weekSales;

            if (weekSales < min) {
                min = weekSales;
                minWeek = i;
            }
            if (weekSales > max) {
                max = weekSales;
                maxWeek = i;
            }

            System.out.printf("Week%d Info%n", (i + 1));
            System.out.printf("Total Sales: $%,.2f%n", weekSales);
            System.out.printf("Avg Daily Sales for Week: $%,.2f%n", (weekSales / 7));
        }

        System.out.printf("Total Sales for all Weeks: $%,.2f%n", totalSales);
        System.out.printf("Avg Weekly Sales: $%,.2f%n", (totalSales / WEEKS_IN_MONTH));
        System.out.printf("Week%d had the highest amount of sales%n", (maxWeek + 1));
        System.out.printf("Week%d had the lowest amount of sales%n", (minWeek + 1));
    }
}
