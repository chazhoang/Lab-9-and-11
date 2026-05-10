import java.io.*;
import java.util.*;
/**
The SalesAnalysisDemo class asks the user for the path to the sales data file, 
checks that the file exists, and then creates a SalesAnalysis object. 
It runs the file‑processing and output methods to display all weekly and monthly sales results
 *
 * @author Chaz Hoang
 * @version v1.0
 * @since 5/10/26
 */
public class SalesAnalysisDemo {

    public static void main(String[] args) throws IOException {

        Scanner kb = new Scanner(System.in);
        String fileName;

        System.out.print("Enter the path to the SalesData.txt file: ");
        fileName = kb.nextLine();

        while (!(new File(fileName).exists())) {
            System.out.print("File not found. Enter again: ");
            fileName = kb.nextLine();
        }

        SalesAnalysis sa = new SalesAnalysis(fileName);
        sa.processFile();
        sa.writeOutput();
    }
}
