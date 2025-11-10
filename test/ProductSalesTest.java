import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductSalesTest {

    @Test
    public void CalculateTotalSales_ReturnsTotalSales() {
        int[][] productSales = {{300, 150, 700}, {250, 200, 600}};
        ProductSales ps = new ProductSales();
        assertEquals(2200, ps.TotalSales(productSales));
    }

    @Test
    public void AverageSales_ReturnsAverageProductSales() {
        int[][] productSales = {{300, 150, 700}, {250, 200, 600}};
        ProductSales ps = new ProductSales();
        assertEquals(366.67, ps.AverageSales(productSales), 0.01);
    }
}