package lk.ijse.electricshop.Controller;

import java.io.IOException;
import javafx.fxml.FXML;
import lk.ijse.electricshop.*;

public class SecondaryController {

    @FXML
    private void switchToPrimary() throws IOException {
        App.setRoot("primary");
    }
}