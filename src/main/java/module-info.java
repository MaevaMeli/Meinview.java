module de.whs.mci.hellofxml {
    requires javafx.controls;
    requires javafx.fxml;

    opens de.whs.mci.hellofxml to javafx.fxml;
    exports de.whs.mci.hellofxml;
}
