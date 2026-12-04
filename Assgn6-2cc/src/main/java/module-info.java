module com.example.assgn62cc {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires org.mariadb.jdbc;

    requires jakarta.persistence;
    requires org.hibernate.orm.core;

    exports entity;
    opens entity to javafx.fxml, org.hibernate.orm.core;

    exports controller;
    opens controller to javafx.fxml;

    exports view;
    opens view to javafx.fxml;
}