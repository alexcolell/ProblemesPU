package problema3;

import java.math.BigDecimal;

public class Receipt {

    private BigDecimal total;
    private boolean closed;

    public Receipt() {
        total = BigDecimal.ZERO;
        closed = false;
    }

    public void addLine(BigDecimal pricePerUnit, int numUnits) throws IsClosedException {

        if (closed) {
            throw new IsClosedException("Receipt is closed");
        }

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
