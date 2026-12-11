package problema8;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;

public class MultipleLinesReceiptTest {
   
    private Receipt receipt;
    private ReceiptPrinter printer;

    @BeforeEach
    void initReceipt() throws IsClosedException, DoesNotExistException {

        receipt = new Receipt();
        printer = new ReceiptPrinterDouble();

        receipt.setProductsDB(new ProductsDBDouble());
        receipt.setReceiptPrinter(printer);

        receipt.addLine("P1", 2);
        receipt.addLine("P2", 3);
    }

    @Test
    void testGetTotal() {

        BigDecimal total = receipt.getTotal();

        assertEquals(0, new BigDecimal("35.00").compareTo(total));
    }

     @Test
    void testAddLine() throws IsClosedException, DoesNotExistException {

        receipt.addLine("P3", 2);
        BigDecimal total = receipt.getTotal();

        assertEquals(0, new BigDecimal("43.00").compareTo(total));
    }

    @Test
    void testAddNonExistingProduct() {

        assertThrows(DoesNotExistException.class, () -> {
            receipt.addLine("P99", 3);
        });

        assertEquals(0, new BigDecimal("35.00").compareTo(receipt.getTotal()));
    }

    @Test
    void testAddTaxes() throws IsClosedException {

        receipt.addTaxes(new BigDecimal("21"));
        BigDecimal total = receipt.getTotal();

        assertEquals(0, new BigDecimal("42.35").compareTo(total));
    }

    @Test
    void addZeroTaxes()  throws IsClosedException {

        receipt.addTaxes(BigDecimal.ZERO);
        BigDecimal total = receipt.getTotal();

        assertEquals(0, new BigDecimal("35.00").compareTo(total));
    }

    @Test
    void testPrintReceipt() {

        assertThrows(IsNotClosedException.class, () -> {
            receipt.printReceipt();
        });

        assertEquals("", printer.getOutput());
    }
}
