package problema8;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;

public class EmptyReceiptTest {
    
    private Receipt receipt;
    private ReceiptPrinter printer;

    @BeforeEach
    void initReceipt() {

        receipt = new Receipt();
        printer = new ReceiptPrinterDouble();

        receipt.setProductsDB(new ProductsDBDouble());
        receipt.setReceiptPrinter(printer);
    }

    @Test
    void testGetTotal() {

        BigDecimal total = receipt.getTotal();

        assertEquals(0, BigDecimal.ZERO.compareTo(total));
    }

    @Test
    void testAddOneUnit() throws IsClosedException, DoesNotExistException {

        receipt.addLine("P1", 1);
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
    void AddNonExistingProduct() {

        assertThrows(DoesNotExistException.class, () -> {
            receipt.addLine("P99", 3);
        });

        assertEquals(0, BigDecimal.ZERO.compareTo(receipt.getTotal()));
    }

    @Test
    void testAddTaxes() throws IsClosedException {

        receipt.addTaxes(new BigDecimal("21"));
        BigDecimal total = receipt.getTotal();

        assertEquals(0, BigDecimal.ZERO.compareTo(total));
    }

    @Test
    void testPrintReceipt() {

        assertThrows(IsNotClosedException.class, () -> {
            receipt.printReceipt();
        });

        assertEquals("", printer.getOutput());
    }
}
