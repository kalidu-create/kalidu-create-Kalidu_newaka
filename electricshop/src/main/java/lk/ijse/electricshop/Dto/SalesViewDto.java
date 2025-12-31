
package lk.ijse.electricshop.Dto;


public class SalesViewDto {
    private int product_id;
    private String product_name;
    private double product_price;
    private int product_quantity;
    private String sale_name;

    public SalesViewDto(int product_id, String product_name,double product_price, int product_quantity, String sale_name) {
        this.product_id = product_id;
        this.product_name = product_name;
        this.product_price = product_price;
        this.product_quantity = product_quantity;
        this.sale_name = sale_name;
    }

    public int getProduct_id() { return product_id; }
    public String getProduct_name() { return product_name; }
    public double getProduct_price() { return product_price; }
    public int getProduct_quantity() { return product_quantity; }
    public String getSale_name() { return sale_name; }
}
    
    

