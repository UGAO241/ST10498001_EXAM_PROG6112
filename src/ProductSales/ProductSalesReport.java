package ProductSales;


public class ProductSalesReport {
    public static void main(String[] args) {
        // Using 2D array for product sales data
        int[][] productSales = {
            {300, 150, 700}, // Year 1: Q1, Q2, Q3
            {250, 200, 600}  // Year 2: Q1, Q2, Q3
        };
        
        String[] quarters = {"Quarter 1", "Quarter 2", "Quarter 3"};
        String[] years = {"Year 1", "Year 2"};
        
        System.out.println("PRODUCT SALES REPORT - 2025");
        
        System.out.println("\n------------------------------");
        
        // Total sales
        int total = 0;
        for (int year = 0; year < productSales.length; year++) {
            for (int quarter = 0; quarter < productSales[year].length; quarter++) {
                total += productSales[year][quarter];
            }
        }
        System.out.println("Total Sales: " + total);
        
        // Average sales
        int numberOfQuarters = productSales.length * productSales[0].length;
        double average = (double) total / numberOfQuarters;
        System.out.println("Average Sales: " + String.format("%.2f", average));
        
        // Max sale
        int maxSale = productSales[0][0];
        for (int year = 0; year < productSales.length; year++) {
            for (int quarter = 0; quarter < productSales[year].length; quarter++) {
                if (productSales[year][quarter] > maxSale) {
                    maxSale = productSales[year][quarter];
                }
            }
        }
        System.out.println("Maximum Sale: " + maxSale);
        
        // Minimum sale
        int minSale = productSales[0][0];
        for (int year = 0; year < productSales.length; year++) {
            for (int quarter = 0; quarter < productSales[year].length; quarter++) {
                if (productSales[year][quarter] < minSale) {
                    minSale = productSales[year][quarter];
                }
            }
        }
        System.out.println("Minimum Sale: " + minSale);
    }
}