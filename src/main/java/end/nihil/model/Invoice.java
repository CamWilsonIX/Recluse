package end.nihil.model;

import java.math.BigDecimal;

public class Invoice {

    private String number;
    private String customerName;
    private BigDecimal total;

    public Invoice(String number, String customerName, BigDecimal total) {
        this.number = number;
        this.customerName = customerName;
        this.total = total;
    }

    public String getNumber() {
        return number;
    }

    public String getCustomerName() {
        return customerName;
    }

    public BigDecimal getTotal() {
        return total;
    }
}
