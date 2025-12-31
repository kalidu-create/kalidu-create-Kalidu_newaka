/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.electricshop.Dto;


public class SalespersonDto {
    
    
    private int sale_id;
    private String sale_name;
    private String contactnumber;
    

    public SalespersonDto() {
    }

    public SalespersonDto(int sale_id, String sale_name, String contactnumber) {
        this.sale_id = sale_id;
        this.sale_name = sale_name;
        this.contactnumber= contactnumber;
    }   

    public int getSale_id() {
        return sale_id;
    }

    public String getSale_name() {
        return sale_name;
    }
     public String getContactnumber() {
        return contactnumber;
    }

    public void setSale_id(int sale_id) {
        this.sale_id = sale_id;
    }

    public void setSale_name(String sale_name) {
        this.sale_name = sale_name;
    }
    public void setContactnumber(String contactnumber) {
        this.contactnumber = contactnumber;
    }

    @Override
    public String toString() {
        return "SalespersonDto{" + "sale_id=" + sale_id + ", sale_name=" + sale_name + ", contactnumber=" + contactnumber + '}';
    }

    
    
    
    
}
