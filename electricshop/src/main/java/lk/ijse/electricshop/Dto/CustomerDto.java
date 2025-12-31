/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.electricshop.Dto;



public class CustomerDto {
    
    
    private int client_id;
    private String client_name;
    private String contactnumber;
   
    public CustomerDto() {
    }

    public CustomerDto(int client_id, String client_name, String contactnumber) {
        this.client_id = client_id;
        this.client_name = client_name;
        this.contactnumber = contactnumber;
    }

    public void setClient_id(int client_id) {
        this.client_id = client_id;
    }

    public void setClient_name(String client_name) {
        this.client_name = client_name;
    }

    public void setContactnumber(String contactnumber) {
        this.contactnumber = contactnumber;
    }

    public int getClient_id() {
        return client_id;
    }

    public String getClient_name() {
        return client_name;
    }

    public String getContactnumber() {
        return contactnumber;
    }

    @Override
    public String toString() {
        return "CustomerDto{" + "client_id=" + client_id + ", client_name=" + client_name + ", contactnumber=" + contactnumber + '}';
    }

}