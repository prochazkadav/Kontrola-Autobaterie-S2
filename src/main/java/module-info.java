module cz.prochazkasps.zkouskagit {
    requires javafx.controls;
    requires javafx.fxml;


    opens cz.prochazkasps.zkouskagit to javafx.fxml;
    exports cz.prochazkasps.zkouskagit;
}