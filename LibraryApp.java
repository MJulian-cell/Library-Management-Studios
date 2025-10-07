package ui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.stage.Stage;

public class LibraryApp extends Application {
    @Override
    public void start(Stage stage)  {

        TabPane tabPane = new TabPane();

        Tab booksTab = new Tab("Books", new BooksView().getView());
        booksTab.setClosable(false);

        tabPane.getTabs().addAll(booksTab);

        Tab memberTab = new Tab("Member", new MembersView().getView());
        memberTab.setClosable(false);

        tabPane.getTabs().addAll(memberTab);

        Scene scene = new Scene(tabPane, 800, 600);
        stage.setScene(scene);
        stage.setTitle("Library Management System");
        stage.show();

    }
    public static void main(String[] args) {
        launch(args);
    }
}
