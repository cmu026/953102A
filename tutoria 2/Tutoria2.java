
//Tutoria 2 
//Natcha Kunta 692115062
//“I wrote this code myself and did not use generative AI to produce any part of it.”
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.StringTokenizer;

public class Tutoria2 {

    static double[] col1 = new double[100];
    static double[] col2 = new double[100];
    static int count = 0;

    public static void main(String[] args) throws FileNotFoundException {
        Scanner in = new Scanner(new File("data.csv"));
        Scanner input = new Scanner(System.in);

        while (in.hasNextLine() && count < 100) {
            String line = in.nextLine();
            Stringtokenizer(line);
        }

        in.close();

        System.out.printf("Read %d rows from data.csv\n", count);

        double sum1 = 0;
        double sum2 = 0;

        for (int i = 0; i < count; i++) {
            sum1 += col1[i];
            sum2 += col2[i];
        }

        System.out.printf("Sum of column 1: %.2f\n", sum1);
        System.out.printf("Sum of column 2: %.2f\n", sum2);

        while (true) {
            System.out.print("Search for (press Enter to finish): ");
            String line = input.nextLine();

            if (line.isEmpty()) {
                break;
            }

            double target = Double.parseDouble(line);

            int index1 = linearSearch(col1, target);
            int index2 = linearSearch(col2, target);
            
            if (index1 != -1) {
                System.out.printf("%.2f found in column 1 at row %d\n", target, index1 + 1);
            } else if (index2 != -1) {
                System.out.printf("%.2f found in column 2 at row %d\n", target, index2 + 1);
            } else {
                System.out.printf("%.2f not found\n", target);
            }
        }

        input.close();
    }

    public static void Stringtokenizer(String line) {
        StringTokenizer tokenizer = new StringTokenizer(line, ",");

        if(tokenizer.hasMoreTokens()) {
            col1[count] = Double.parseDouble(tokenizer.nextToken());
        }
        if(tokenizer.hasMoreTokens()) {
            col2[count] = Double.parseDouble(tokenizer.nextToken());
            count++;
        }
    }

    public static int linearSearch(double[] arr, double target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }
}
