package problema3;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;

public class ClosedReceiptTest {

    private Receipt receipt;

    @BeforeEach
    void initReceipt() throws IsClosedException {

        receipt = new Receipt();

        receipt.addLine(new BigDecimal("10.00"), 2);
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
            receipt.addLine(new BigDecimal("5.00"), 2);
        });

        assertEquals(0, new BigDecimal("24.20").compareTo(receipt.getTotal()));
    }

    @Test
    void testAddTaxes() {

        assertThrows(IsClosedException.class, () -> {
            receipt.addTaxes(new BigDecimal("10"));
        });

        assertEquals(0, new BigDecimal("24.20").compareTo(receipt.getTotal()));
    }
}