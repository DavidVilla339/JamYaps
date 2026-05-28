module org.example.jamyaps {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.net.http;
    requires com.google.gson;
    requires java.ws.rs;
    requires org.hibernate.orm.core;
    requires jakarta.persistence;
    requires org.postgresql.jdbc;
    requires java.validation;
    requires java.naming;
    requires javafx.graphics;
    requires jdk.httpserver;
    requires java.desktop;


    opens org.example.jamyaps.controller to javafx.fxml;

    // requires org.example.jamyaps;
    // requires java.xml.bind;

    opens org.example.jamyaps.HibernateORM.entity to org.hibernate.orm.core;
    opens org.example.jamyaps to javafx.fxml;
    exports org.example.jamyaps;
    opens org.example.jamyaps.controller.page to javafx.fxml;
    opens org.example.jamyaps.controller.itemSpotify to javafx.fxml;
    exports org.example.jamyaps.controller.itemSpotify;
    exports org.example.jamyaps.controller.itemDB;
    opens org.example.jamyaps.controller.itemDB to javafx.fxml;
    opens org.example.jamyaps.controller.itemPageSpotify to javafx.fxml;
    exports org.example.jamyaps.controller.itemPageSpotify;

    opens org.example.jamyaps.controller.itemPageDB to javafx.fxml;
    exports org.example.jamyaps.SpotifyAPI.models.modelObjects;
    opens org.example.jamyaps.SpotifyAPI.models.modelObjects to javafx.fxml;


}
