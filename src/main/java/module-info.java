module org.arcctg.lab3_oop {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.ikonli.fontawesome5;
    requires org.controlsfx.controls;
    requires static lombok;

    opens org.arcctg.lab3_oop to javafx.fxml;
    exports org.arcctg.lab3_oop;
}