package problema5;

import java.math.BigDecimal;

public class ProductsDBDouble implements ProductsDB {

    @Override 
    public BigDecimal getPrice(String productID) throws DoesNotExistException {

        if("P1".equals(productID)) {
            return new BigDecimal("10.00");
        }

        if("P2".equals(productID)) {
            return new BigDecimal("5.00");
        }

        if("P3".equals(productID)) {
            return new BigDecimal("4.00");
        }

        throw new DoesNotExistException("Product not found");
    }
     
}
