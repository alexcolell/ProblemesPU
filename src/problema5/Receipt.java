package problema5;

import java.math.BigDecimal;

public class Receipt {

    private BigDecimal total;
    private boolean closed;
    private ProductsDB productsDB;

    public Receipt() {
        total = BigDecimal.ZERO;
        closed = false;
    }

    public void setProductsDB(ProductsDB productsDB) {
        this.productsDB = productsDB;
    }

    public void addLine(String productID, int numUnits) throws IsClosedException, DoesNotExistException {

        if (closed) {
            throw new IsClosedException("Receipt is closed");
        }

        BigDecimal pricePerUnit = productsDB.getPrice(productID);

        BigDecimal amount = pricePerUnit.multiply(
            BigDecimal.valueOf(numUnits));

        total = total.add(amount);
    }

    public void addTaxes(BigDecimal percent) throws IsClosedException {

        if (closed) {
            throw new IsClosedException("Receipt is closed");
        }

        BigDecimal taxes = total.multiply(percent)
            .divide(new BigDecimal("100"));

        total = total.add(taxes);
        closed = true;
    }

    public BigDecimal getTotal() {
        return total;
    }
}