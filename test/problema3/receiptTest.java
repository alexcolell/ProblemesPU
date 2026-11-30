package problema3;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

public class receiptTest {

    private receipt receipt;

    @BeforeEach
    void initReceipt() {
        receipt = new receipt();
    }

    @Test 
    void testEmptyReceipt() {
        
        BigDecimal total = receipt.getTotal();

        assertEquals(0, BigDecimal.ZERO.compareTo(total));
    }

    @Test 
    void testAddOneUnit() throws isClosedException {

        receipt.addLine(new BigDecimal("10.50"), 1);
        BigDecimal total = receipt.getTotal();

        assertEquals(0, new BigDecimal("10.50").compareTo(total));
    }

    @Test 
    void testAddMultipleUnits() throws isClosedException {

        receipt.addLine(new BigDecimal("10.50"),3);
        BigDecimal total = receipt.getTotal();

        assertEquals(0, new BigDecimal("31.50").compareTo(total));
    } 

    @Test 
    void testAddMultipleLines() throws isClosedException {

        receipt.addLine(new BigDecimal("10.50"), 3);
        receipt.addLine(new BigDecimal("5.00"), 2);
        BigDecimal total = receipt.getTotal();

        assertEquals(0, new BigDecimal("41.50").compareTo(total));
    }

    @Test 
    void testAddTaxes() throws isClosedException {
        
        receipt.addLine(new BigDecimal("10.00"), 2);
        receipt.addTaxes(new BigDecimal("21"));
        BigDecimal total = receipt.getTotal();

        assertEquals(0, new BigDecimal("24.20").compareTo(total));
    }

    @Test 
    void testZeroTaxes() throws isClosedException {

        receipt.addLine(new BigDecimal("10.00"), 2);
        receipt.addTaxes(BigDecimal.ZERO);
        BigDecimal total = receipt.getTotal();

        assertEquals(0, new BigDecimal("20.00").compareTo(total));
    }

    @Test 
    void testTaxesOnEmptyReceipt() throws isClosedException {

        receipt.addTaxes(new BigDecimal("21"));
        BigDecimal total = receipt.getTotal();

        assertEquals(0, BigDecimal.ZERO.compareTo(total));
    }

    @Test 
    void testAddLineToClosedReceipt() throws isClosedException {

        receipt.addLine(new BigDecimal("10.00"), 2);
        receipt.addTaxes(new BigDecimal("21"));

        assertThrows(isClosedException.class, () -> {
            receipt.addLine(new BigDecimal("5.00"), 2);
        });

        assertEquals(0, new BigDecimal("24.20").compareTo(receipt.getTotal()));
    }

    @Test 
    void testAddTaxesToClosedReceipt() throws isClosedException {

        receipt.addLine(new BigDecimal("10.00"), 2);
        receipt.addTaxes(new BigDecimal("21"));

        assertThrows(isClosedException.class, () -> {
            receipt.addTaxes(new BigDecimal("21"));
        });

        assertEquals(0, new BigDecimal("24.20").compareTo(receipt.getTotal()));
    }
}