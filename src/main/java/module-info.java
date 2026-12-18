module com.example.musilafuchs {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.musilafuchs to javafx.fxml;
    exports com.example.musilafuchs;
}