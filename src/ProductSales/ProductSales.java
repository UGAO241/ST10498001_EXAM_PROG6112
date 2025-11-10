package ProductSales;

// ProductSales.java
public class ProductSales implements IProduct {
    
    @Override
    public int TotalSales(int[][] productSales) {
        if (productSales == null || productSales.length == 0) {
            return 0;
        }
        
        int total = 0;
        for (int[] yearSales : productSales) {
            for (int sale : yearSales) {
                total += sale;
            }
        }
        return total;
    }
    
    @Override
    public double AverageSales(int[][] productSales) {
        if (productSales == null || productSales.length == 0) {
            return 0.0;
        }
        
        int totalSales = TotalSales(productSales);
        int numberOfQuarters = productSales.length * productSales[0].length;
        
        return (double) totalSales / numberOfQuarters;
    }
    
    @Override
    public int MaxSale(int[][] productSales) {
        if (productSales == null || productSales.length == 0) {
            return 0;
        }
        
        int maxSale = Integer.MIN_VALUE;
        for (int[] yearSales : productSales) {
            for (int sale : yearSales) {
                if (sale > maxSale) {
                    maxSale = sale;
                }
            }
        }
        return maxSale;
    }
    
    @Override
    public int MinSale(int[][] productSales) {
        if (productSales == null || productSales.length == 0) {
            return 0;
        }
        
        int minSale = Integer.MAX_VALUE;
        for (int[] yearSales : productSales) {
            for (int sale : yearSales) {
                if (sale < minSale) {
                    minSale = sale;
                }
            }
        }
        return minSale;
    }
    
    // Helper method to display the report using the interface methods
    public void displaySalesReport(int[][] productSales) {
        System.out.println("=== PRODUCT SALES REPORT USING INTERFACE ===");
        
        String[] quarters = {"Quarter 1", "Quarter 2", "Quarter 3"};
        
        // Display quarterly data
        for (int quarter = 0; quarter < productSales[0].length; quarter++) {
            System.out.println("\n" + quarters[quarter]);
            for (int year = 0; year < productSales.length; year++) {
                System.out.println("\tYear " + (year + 1) + ": " + productSales[year][quarter]);
            }
        }
        
        // Display calculations using interface methods
        System.out.println("\n=== SUMMARY STATISTICS USING INTERFACE METHODS ===");
        System.out.println("Total Sales for 2 years: " + TotalSales(productSales));
        System.out.println("Average Quarterly Sales: " + String.format("%.2f", AverageSales(productSales)));
        System.out.println("Maximum Quarterly Sale: " + MaxSale(productSales));
        System.out.println("Minimum Quarterly Sale: " + MinSale(productSales));
    }
}
