package ProductSales;

public interface IProduct {
    int TotalSales(int[][] productSales);
    double AverageSales(int[][] productSales);
    int Maxsale(int[][] productSales);
    int Minsale(int[][] productSales);
}
