
public class ProductSalesApp {
    public static void main(String[] args) {
        
        int [][] productSales = {
            {300, 150, 700},  // Year 1
            {250, 200, 600}   // Year 2
        };
        //declaration
        ProductSales ps = new ProductSales();

        int total = ps.TotalSales(productSales);
        double average = ps.AverageSales(productSales);
        int max = ps.MaxSale(productSales);
        int min = ps.MinSale(productSales);

        System.out.println("PRODUCT SALES REPORT - 2025"); //subtraction
        System.out.println("------------------------");
        System.out.println("Total sales:    " + total);
        System.out.println("Average sales:  " + Math.round(average));
        System.out.println("Maximum sale:   " + max);
        System.out.println("Minimum sale:   " + min);
        System.out.println("------------------------");
    }
}
    
