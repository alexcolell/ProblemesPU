package problema3;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;

public class MultipleLinesReceiptTest {

    private Receipt receipt;

    @BeforeEach
    void initReceipt() throws IsClosedException {

        receipt = new Receipt();

        receipt.addLine(new BigDecimal("10.00"), 2);
        receipt.addLine(new BigDecimal("5.00"), 3);
    }

    @Test
    void testGetTotal() {

        BigDecimal total = receipt.getTotal();
        assertEquals(0, new BigDecimal("35.00").compareTo(total));
    }

    @Test
    void testAddLine() throws IsClosedException {

        receipt.addLine(new BigDecimal("4.00"), 2);
        BigDecimal total = receipt.getTotal();

        assertEquals(0, new BigDecimal("43.00").compareTo(total));
    }

    @Test
    void testAddTaxes() throws IsClosedException {

        receipt.addTaxes(new BigDecimal("21"));
        BigDecimal total = receipt.getTotal();

        assertEquals(0, new BigDecimal("42.35").compareTo(total));
    }

    @Test
    void testZeroTaxes() throws IsClosedException {

        receipt.addTaxes(BigDecimal.ZERO);
        BigDecimal total = receipt.getTotal();

        assertEquals(0, new BigDecimal("35.00").compareTo(total));
    }
}