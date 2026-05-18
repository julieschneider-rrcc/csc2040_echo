module edu.cccs.csc2040.echo {
    requires javafx.controls;
    requires javafx.fxml;

    opens edu.cccs.csc2040.echo to javafx.fxml;
    exports edu.cccs.csc2040.echo;
}
