package problema5;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;

public class ClosedReceiptTest {
    
    private Receipt receipt;

    @BeforeEach 
    void initReceipt() throws IsClosedException, DoesNotExistException {

        receipt = new Receipt();
        receipt.setProductsDB(new ProductsDBDouble());

        receipt.addLine("P1", 2);
        receipt.addTaxes(new BigDecimal("21"));
    }

    @Test 
    void testGetTotal() {

        BigDecimal total = receipt.getTotal();

        assertEquals(0, new BigDecimal("24.20").compareTo(total));
    }

    @Test
    void testAddLine() {

        assertThrows(IsClosedException.class, () -> {
            receipt.addLine("P2", 3);
        });

        assertEquals(0, new BigDecimal("24.20").compareTo(receipt.getTotal()));
    }

    @Test 
    void testAddNonExistingProduct() {
        assertThrows(IsClosedException.class, () -> {
            receipt.addLine("P8", 2);
        });

        assertEquals(0, new BigDecimal("24.20").compareTo(receipt.getTotal()));
    }

    @Test 
    void testAddTaxes() {
       
        assertThrows(IsClosedException.class, () -> {
            receipt.addTaxes(new BigDecimal("21"));
        });

        assertEquals(0, new BigDecimal("24.20").compareTo(receipt.getTotal()));
    }

    @Test 
    void testZeroTaxes() {
        assertThrows(IsClosedException.class, () -> {
            receipt.addTaxes(BigDecimal.ZERO);
        });

        assertEquals(0, new BigDecimal("24.20").compareTo(receipt.getTotal()));
    }
}
