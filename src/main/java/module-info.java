module org.arcctg.lab3_oop {
    requires javafx.controls;
    requires javafx.fxml;

    requires static lombok;

    opens org.arcctg.lab3_oop to javafx.fxml;
    exports org.arcctg.lab3_oop;
}