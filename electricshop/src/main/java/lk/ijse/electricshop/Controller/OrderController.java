/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.electricshop.Controller;



import java.net.URL;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.electricshop.Dto.CustomerDto;
import lk.ijse.electricshop.Dto.StockDto;
import lk.ijse.electricshop.Dto.OrderDto;
import lk.ijse.electricshop.Dto.OrderStockDto;
import lk.ijse.electricshop.Dto.TM.OrderTM;
import lk.ijse.electricshop.Model.Customermodel;
import lk.ijse.electricshop.Model.Stockmodel;
import lk.ijse.electricshop.Model.Ordermodel;

public class OrderController implements Initializable {

    @FXML
    private ComboBox<String> comboCustomerId;

    @FXML
    private ComboBox<String> comboItemId;

    @FXML
    private Label lblCustomercontactValue;

    @FXML
    private Label lblCustomerNameValue;

   

    @FXML
    private Label lblItemNameValue;

    @FXML
    private Label lblItemPriceValue;

    @FXML
    private Label lblItemQtyValue;

    @FXML
    private TextField orderQtyField;

    @FXML
    private TableColumn<OrderTM, Integer> colItemId;

    @FXML
    private TableColumn<OrderTM, String> colItemName;

    @FXML
    private TableColumn<OrderTM, Double> colUnitPrice;

    @FXML
    private TableColumn<OrderTM, Integer> colOrderQty;

    @FXML
    private TableColumn<OrderTM, Double> colItemTotal;

    @FXML
    private TableView<OrderTM> tableOrderItem;

    @FXML
    private Label lblTotalValue;

    private final Customermodel customerModel = new Customermodel();
    private final Stockmodel itemModel = new Stockmodel();
    private Ordermodel orderModel = new Ordermodel();

    private final ObservableList<OrderTM> orderItemObList = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle rb) {

        colItemId.setCellValueFactory(new PropertyValueFactory<>("itemId"));
        colItemName.setCellValueFactory(new PropertyValueFactory<>("itemName"));
        colUnitPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        colOrderQty.setCellValueFactory(new PropertyValueFactory<>("orderQTY"));
        colItemTotal.setCellValueFactory(new PropertyValueFactory<>("itemTotal"));

        loadCustomerIds();
        loadItemIds();
    }


    private void loadCustomerIds() {
        try {
            List<CustomerDto> customerList = customerModel.getAllCustomers();
            ObservableList<String> obList = FXCollections.observableArrayList();

            for (CustomerDto customer : customerList) {
                obList.add(String.valueOf(customer.getClient_id()));
            }
            comboCustomerId.setItems(obList);

        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load customers").show();
        }
    }


    private void loadItemIds() {
        try {
            List<StockDto> itemList = itemModel.getAllCustomers();
            ObservableList<String> obList = FXCollections.observableArrayList();

            for (StockDto item : itemList) {
                obList.add(String.valueOf(item.getProduct_id()));
            }
            comboItemId.setItems(obList);

        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load items").show();
        }
    }


    @FXML
    private void handleSelectCustomerId(ActionEvent event) {

        String selectedId = comboCustomerId.getValue();
        if (selectedId == null) return;

        try {
            CustomerDto customerDTO = customerModel.searchCustomer(Integer.parseInt(selectedId));
            if (customerDTO == null) return;

            lblCustomerNameValue.setText(customerDTO.getClient_name());
            lblCustomercontactValue.setText(String.valueOf(customerDTO.getContactnumber()));
        
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @FXML
    private void handleSelectItemId(ActionEvent event) {

        String selectedId = comboItemId.getValue();
        if (selectedId == null) return;

        try {
            StockDto itemDTO = itemModel.searchProduct(selectedId);
            if (itemDTO == null) return;

            lblItemNameValue.setText(itemDTO.getProduct_name());
            lblItemQtyValue.setText(String.valueOf(itemDTO.getProduct_quantity()));
            lblItemPriceValue.setText(String.valueOf(itemDTO.getProduct_price()));
         
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @FXML
    private void handlAddToCart(ActionEvent event) {

        if (comboItemId.getValue() == null || orderQtyField.getText().isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Select item & enter qty").show();
            return;
        }

        int availableQty = Integer.parseInt(lblItemQtyValue.getText());
        int orderQty = Integer.parseInt(orderQtyField.getText());

        if (orderQty > availableQty) {
            new Alert(Alert.AlertType.ERROR, "Invalid quantity").show();
            return;
        }

        double price = Double.parseDouble(lblItemPriceValue.getText());

        OrderTM tm = new OrderTM(
                Integer.parseInt(comboItemId.getValue()),
                lblItemNameValue.getText(),
                price,
                orderQty,
                price * orderQty
        );

        orderItemObList.add(tm);
        tableOrderItem.setItems(orderItemObList);
        calculateTotal();
    }


    private void calculateTotal() {
        double total = 0;
        for (OrderTM tm : orderItemObList) {
            total += tm.getItemTotal();
        }
        lblTotalValue.setText(String.valueOf(total));
    }

    @FXML
    private void handlePlaceOrder(ActionEvent event) {
         try {
            String customerId = comboCustomerId.getSelectionModel().getSelectedItem();
           
            List<OrderStockDto> orderItems = new ArrayList<>();

            for (OrderTM orderItemTM : orderItemObList){

           OrderStockDto orderItemDTO = new OrderStockDto(
                        orderItemTM.getItemId(), 
                        orderItemTM.getOrderQTY(), 
                        orderItemTM.getUnitPrice()
                );

                orderItems.add(orderItemDTO);
            }

          
            OrderDto orderDTO = new OrderDto(Integer.parseInt(customerId), new Date(), orderItems);
        
            boolean isOrderPlaced = orderModel.placeOrder(orderDTO);
        
            if(isOrderPlaced) {
                new Alert(Alert.AlertType.INFORMATION, "Order placed successfully!").show();
            }
            
        } catch(Exception e) {
            e.printStackTrace();
             new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
        
    }
     
}