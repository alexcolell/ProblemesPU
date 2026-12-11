package problema8;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;

public class ClosedOneLineReceiptTest {
    
    private Receipt receipt;
    private ReceiptPrinter printer;
    private ProductsDBDouble productsDB;

    @BeforeEach
    void initReceipt() throws IsClosedException, DoesNotExistException {

        receipt = new Receipt();
        printer = new ReceiptPrinterDouble();
        productsDB = new ProductsDBDouble();

        receipt.setProductsDB(productsDB);
        receipt.setReceiptPrinter(printer);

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
            receipt.addLine("P99", 3);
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

    @Test
    void testPrintReceipt() throws IsNotClosedException, DoesNotExistException {

        receipt.printReceipt();

        String expected = "Acme S.A.\n"
                        + "Product 1\t2\t10.00\n"
                        + "TAXES\t4.20\n"
                        + "--------------\n"
                        + "TOTAL\t24.20\n";

        String output = printer.getOutput();

        assertEquals(expected, output);
    }

    @Test
    void testPrintNonExistingProduct() {

        productsDB.removeProduct("P1");

        assertThrows(DoesNotExistException.class, () -> {
            receipt.printReceipt();
        });

        assertEquals(0, new BigDecimal("24.20").compareTo(receipt.getTotal()));
    }
}
