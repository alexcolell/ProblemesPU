package problema8;

import java.math.BigDecimal;

public interface ProductsDB {
    
    BigDecimal getPrice(String productID) throws DoesNotExistException;

    ProductsDTO getProduct(String productID) throws DoesNotExistException;
}
