module TeachRate {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
	requires jbcrypt;

    opens application to javafx.fxml, javafx.base;

    exports application;
}