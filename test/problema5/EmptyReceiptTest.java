package problema5;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;

public class EmptyReceiptTest {

    private Receipt receipt;

    @BeforeEach 
    void initReceipt() {
        receipt = new Receipt();
        receipt.setProductsDB(new ProductsDBDouble());
    }

    @Test 
    void testGetTotal() {

        BigDecimal total = receipt.getTotal();

        assertEquals(0, BigDecimal.ZERO.compareTo(total));
    }
    
    @Test 
    void testAddOneUnit() throws IsClosedException, DoesNotExistException {

        receipt.addLine("P1",1);
        BigDecimal total = receipt.getTotal();

        assertEquals(0, new BigDecimal("10.00").compareTo(total));
    }

    @Test 
    void testAddMultipleUnits() throws IsClosedException, DoesNotExistException {

        receipt.addLine("P1", 3);
        BigDecimal total = receipt.getTotal();

        assertEquals(0, new BigDecimal("30.00").compareTo(total));
    }

    @Test 
    void testAddNonExistingProduct() {

        assertThrows(DoesNotExistException.class, () -> {
            receipt.addLine("P7", 2);
        });

        assertEquals(0, BigDecimal.ZERO.compareTo(receipt.getTotal()));
    }

    @Test 
    void testAddTaxes() throws IsClosedException {

        receipt.addTaxes(new BigDecimal("21"));
        BigDecimal total = receipt.getTotal(); 

        assertEquals(0, BigDecimal.ZERO.compareTo(total));
    }
}
