module com.example.subflowconfigadm {
    requires javafx.controls;
    requires javafx.fxml;
    requires jakarta.persistence;

    requires org.hibernate.orm.core;

    opens com.example.subflowconfigadm to javafx.fxml;
    opens com.example.subflowconfigadm.model to org.hibernate.orm.core;

    exports com.example.subflowconfigadm;
    exports com.example.subflowconfigadm.controller;
    opens com.example.subflowconfigadm.controller to javafx.fxml;
}