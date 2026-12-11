package problema8;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class Receipt {

    private BigDecimal total;
    private BigDecimal taxes;
    private boolean closed;

    private ProductsDB productsDB;
    private ReceiptPrinter receiptPrinter;

    private List<ReceiptLine> lines;

    private static class ReceiptLine {

        private String productID;
        private int quantity;

        public ReceiptLine(String productID, int quantity) {
            this.productID = productID;
            this.quantity = quantity;
        }
    }

    public Receipt() {

        total = BigDecimal.ZERO;
        taxes = BigDecimal.ZERO;
        closed = false;

        lines = new ArrayList<>();
    }

    public void setProductsDB(ProductsDB productsDB) {
        this.productsDB = productsDB;
    }

    public void setReceiptPrinter(ReceiptPrinter receiptPrinter) {
        this.receiptPrinter = receiptPrinter;
    }

    public void addLine(String productID, int numUnits) throws IsClosedException, DoesNotExistException {
        
        if (closed) {
            throw new IsClosedException("Receipt is closed");
        }

        BigDecimal pricePerUnit = productsDB.getPrice(productID);

        BigDecimal amount = pricePerUnit.multiply(BigDecimal.valueOf(numUnits));

        total = total.add(amount);

        lines.add(new ReceiptLine(productID, numUnits));
    }
    

    public void addTaxes(BigDecimal percent) throws IsClosedException {

        if (closed) {
            throw new IsClosedException("Receipt is closed");
        }

        taxes = total.multiply(percent).divide(new BigDecimal("100"));

        total = total.add(taxes);

        closed = true;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void printReceipt() throws DoesNotExistException, IsNotClosedException {

        if (!closed) {
            throw new IsNotClosedException("Receipt is not closed");
        }

        receiptPrinter.init();

        for (ReceiptLine line : lines) {

            ProductsDTO product =
                productsDB.getProduct(line.productID);

            receiptPrinter.addProduct(
                product.getDescription(),
                line.quantity,
                product.getPrice()
            );
        }

        receiptPrinter.addTaxes(
            taxes.setScale(2, RoundingMode.HALF_UP));

        receiptPrinter.print(
            total.setScale(2, RoundingMode.HALF_UP));
    }
}