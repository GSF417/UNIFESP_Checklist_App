module br.unifesp.gsferreira16.unifespchecklist {
    requires javafx.fxml;
    requires javafx.controls;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;
    requires com.jfoenix;
    requires org.apache.pdfbox;
    requires com.fasterxml.jackson.databind;
    requires java.desktop;

    opens br.unifesp.gsferreira16.unifespchecklist to javafx.fxml;
    exports br.unifesp.gsferreira16.unifespchecklist;
    exports br.unifesp.gsferreira16.classmenumanager;
}