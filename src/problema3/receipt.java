package problema3;

import java.math.BigDecimal;

public class receipt {

    private BigDecimal total;
    private boolean closed;

    public receipt() {
        total = BigDecimal.ZERO;
        closed = false;
    }

    public void addLine(BigDecimal pricePerUnit, int numUnits)
            throws isClosedException {

        if (closed) {
            throw new isClosedException("Receipt is closed");
        }

        BigDecimal amount = pricePerUnit.multiply(
            BigDecimal.valueOf(numUnits));

        total = total.add(amount);
    }

    public void addTaxes(BigDecimal percent)
            throws isClosedException {

        if (closed) {
            throw new isClosedException("Receipt is closed");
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