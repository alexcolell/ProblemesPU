package problema8;

import java.math.BigDecimal;

public class ReceiptPrinterDouble implements ReceiptPrinter {
    
    private String output = "";

    @Override
    public void init() {
        
        output = "Acme S.A.\n";
    }

    @Override
    public void addProduct(String description, int quantity, BigDecimal price) {

        output += description + "\t" + quantity + "\t" + price + "\n";
    }

    @Override
    public void addTaxes(BigDecimal taxes) {

        output += "TAXES\t" + taxes + "\n";
    }

    @Override
    public void print(BigDecimal total) {

        output += "--------------\n";
        output += "TOTAL\t" + total + "\n";
    }

    @Override
    public String getOutput() {
        return output;
    }
}
