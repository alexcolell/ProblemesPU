package problema8;

import java.math.BigDecimal;

public class ProductsDBDouble implements ProductsDB {

    private String removedProduct;

    public void removeProduct(String productID) {
        removedProduct = productID;
    }

    @Override
    public BigDecimal getPrice(String productID) throws DoesNotExistException {

         if (productID.equals(removedProduct)) {
            throw new DoesNotExistException("Product not found");
        }

        if("P1".equals(productID)) {
            return new BigDecimal("10.00");
        }

        if("P2".equals(productID)){
            return new BigDecimal("5.00");
        }

        if("P3".equals(productID)) {
            return new BigDecimal("4.00");
        }

        throw new DoesNotExistException("Product not found");
    }

     public ProductsDTO getProduct(String productID) throws DoesNotExistException {

        ProductsDTO product = new ProductsDTO();

        product.setProductID(productID);
        product.setPrice(getPrice(productID));
        
        if("P1".equals(productID)) {
            product.setDescription("Product 1");
        }

        if("P2".equals(productID)) {
            product.setDescription("Product 2");
        }

        if("P3".equals(productID)) {
            product.setDescription("Product 3");
        }

        return product;
     }
    
}
