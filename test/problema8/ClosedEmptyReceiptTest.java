package problema8;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;

public class ClosedEmptyReceiptTest {
    
    private Receipt receipt;
    private ReceiptPrinter printer;

    @BeforeEach
    void initReceipt() throws IsClosedException {

        receipt = new Receipt();
        printer = new ReceiptPrinterDouble();

        receipt.setProductsDB(new ProductsDBDouble());
        receipt.setReceiptPrinter(printer);

        receipt.addTaxes(new BigDecimal("21"));
    }

   @Test
    void testGetTotal() {

        BigDecimal total = receipt.getTotal();

        assertEquals(0, BigDecimal.ZERO.compareTo(total));
    }

    @Test
    void testAddLine() {
        
        assertThrows(IsClosedException.class, () -> {
            receipt.addLine("P1", 3);
        });

        assertEquals(0, BigDecimal.ZERO.compareTo(receipt.getTotal()));
    }

    @Test
    void testAddNonExistingProduct() {
        
        assertThrows(IsClosedException.class, () -> {
            receipt.addLine("P99", 3);
        });

        assertEquals(0, BigDecimal.ZERO.compareTo(receipt.getTotal()));
    }

    @Test
    void testAddTaxes() {
        
        assertThrows(IsClosedException.class, () -> {
            receipt.addTaxes(new BigDecimal("10"));
        });

        assertEquals(0, BigDecimal.ZERO.compareTo(receipt.getTotal()));
    }

    @Test
    void testPrintReceipt() throws IsNotClosedException, DoesNotExistException {

        receipt.printReceipt();

        String expected = "Acme S.A.\n"
                        + "TAXES\t0.00\n"
                        + "--------------\n"
                        + "TOTAL\t0.00\n";

        String output = printer.getOutput();

        assertEquals(expected, output);
    }
}
