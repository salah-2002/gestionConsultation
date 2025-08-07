/**
 * 
 */
/**
 * @author toshiba
 *
 */
module gestionConsultations {
	requires javafx.graphics;
	requires javafx.controls;
	requires javafx.fxml;
	
	   // 👇 FIX: Add this line to make the package visible
    opens application to javafx.graphics;
    opens controllers to javafx.fxml;
    opens models to javafx.base;
    exports application;

}