//implement previous 
public class ProductSales implements IProduct {
    
     @Override
    public int TotalSales(int [][] productSales) {
        int total = 0;
        for (int[] row : productSales) {
            for (int value : row) {
                total += value;
            }
        }
        return total;
    }

    @Override
    public double AverageSales(int [][] productSales) {
        int total = 0;
        int count = 0;
        for (int[] row : productSales) {
            for (int value : row) {
                total += value;
                count++;
            }
        }
        //return
        return (double) total / count;
    }

    @Override
    public int MaxSale(int[][] productSales) {
        int max = productSales[0][0];
        for (int[] row : productSales) {
            for (int value : row) {
                if (value > max) {
                    max = value;
                }
            }
        }
        return max;
    }

    @Override
    public int MinSale(int[][] productSales) {
        int min = productSales[0][0];
        for (int[] row : productSales) {
            for (int value : row) {
                if (value < min) {
                    min = value;
                }
            }
        }
        return min;
    }
}
    
