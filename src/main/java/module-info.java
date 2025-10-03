module com.brunodc.medsfx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.brunodc.medsfx to javafx.fxml;
    exports com.brunodc.medsfx;
}