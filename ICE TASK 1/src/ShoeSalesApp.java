public class ShoeSalesApp {

    public static void main(String[] args) {
        // Headers and labels
        String[] brands = {"NIKE", "ADIDAS", "REEBOK"};
        String[] quarters = {"Q1", "Q2", "Q3", "Q4"};

        // 2D Array storing sales data: [Quarter][Brand]
        int[][] salesData = {
                {100, 150, 70},  // Q1
                {88,  92,  103}, // Q2
                {75,  45,  90},  // Q3
                {65,  95,  175}  // Q4
        };

        // Header section
        System.out.println("ULTIMATE SHOE SALES");
        System.out.println("--------------------------------------------------");
        System.out.printf("%-12s %-12s %-12s %-12s%n", "QUARTER", brands[0], brands[1], brands[2]);
        System.out.println("--------------------------------------------------");

        // Display quarterly sales figures
        for (int q = 0; q < salesData.length; q++) {
            System.out.printf("%-12s %-12d %-12d %-12d%n",
                    quarters[q],
                    salesData[q][0],
                    salesData[q][1],
                    salesData[q][2]);
        }

        System.out.println("--------------------------------------------------");

        // Arrays to store summary results for each brand
        int[] totals = new int[brands.length];
        double[] averages = new double[brands.length];
        int[] mins = new int[brands.length];
        int[] maxs = new int[brands.length];

        // Process statistics per brand (column by column)
        for (int b = 0; b < brands.length; b++) {
            int total = 0;
            int min = salesData[0][b];
            int max = salesData[0][b];

            for (int q = 0; q < salesData.length; q++) {
                int currentVal = salesData[q][b];
                total += currentVal;

                if (currentVal < min) {
                    min = currentVal;
                }
                if (currentVal > max) {
                    max = currentVal;
                }
            }

            totals[b] = total;
            averages[b] = (double) total / salesData.length;
            mins[b] = min;
            maxs[b] = max;
        }

        // Display summary section
        System.out.printf("%-12s %-12d %-12d %-12d%n", "TOTAL:", totals[0], totals[1], totals[2]);
        System.out.printf("%-12s %-12.1f %-12.1f %-12.1f%n", "AVERAGE:", averages[0], averages[1], averages[2]);
        System.out.printf("%-12s %-12d %-12d %-12d%n", "MIN:", mins[0], mins[1], mins[2]);
        System.out.printf("%-12s %-12d %-12d %-12d%n", "MAX:", maxs[0], maxs[1], maxs[2]);
        System.out.println("--------------------------------------------------");
    }
}