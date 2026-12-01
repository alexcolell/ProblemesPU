package problema3;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;

public class EmptyReceiptTest {

    private Receipt receipt;

    @BeforeEach
    void initReceipt() {
        receipt = new Receipt();
    }

    @Test
    void testGetTotal() {

        BigDecimal total = receipt.getTotal();
        assertEquals(0, BigDecimal.ZERO.compareTo(total));
    }

    @Test
    void testAddOneUnit() throws IsClosedException {

        receipt.addLine(new BigDecimal("10.50"), 1);
        BigDecimal total = receipt.getTotal();

        assertEquals(0, new BigDecimal("10.50").compareTo(total));
    }

    @Test
    void testAddMultipleUnits() throws IsClosedException {

        receipt.addLine(new BigDecimal("10.50"), 3);
        BigDecimal total = receipt.getTotal();

        assertEquals(0, new BigDecimal("31.50").compareTo(total));
    }

    @Test
    void testAddTaxes() throws IsClosedException {

        receipt.addTaxes(new BigDecimal("21"));
        BigDecimal total = receipt.getTotal();

        assertEquals(0, BigDecimal.ZERO.compareTo(total));
    }
}