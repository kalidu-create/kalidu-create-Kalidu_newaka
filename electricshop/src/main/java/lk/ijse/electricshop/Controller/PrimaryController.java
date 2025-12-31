package lk.ijse.electricshop.Controller;

import lk.ijse.electricshop.*;
import java.io.IOException;
import javafx.fxml.FXML;


public class PrimaryController {

    @FXML
    private void switchToSecondary() throws IOException {
        App.setRoot("secondary");
    }
}
