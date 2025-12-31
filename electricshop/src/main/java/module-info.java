module lk.ijse.electricshop {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;
    requires java.sql;
    requires net.sf.jasperreports.core;
    


    opens lk.ijse.electricshop.Controller to javafx.fxml;
    opens lk.ijse.electricshop.Dto to javafx.base;
    exports lk.ijse.electricshop;
    exports lk.ijse.electricshop.Controller;
    exports lk.ijse.electricshop.Dto;
    exports lk.ijse.electricshop.Dto.TM;
}


