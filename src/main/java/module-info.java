module mz.co.atvunidade1 {
    requires javafx.controls;
    requires javafx.fxml;


    opens mz.co.atvunidade1 to javafx.fxml;
    exports mz.co.atvunidade1;
}