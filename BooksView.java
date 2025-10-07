package ui;

import dao.BookDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import model.Books;


public class BooksView {
    private TableView<Books> table;
    private ObservableList<Books> data;
    private BookDAO bookDAO;

    public BorderPane getView() {
        BookDAO bookDAO = new BookDAO();
        BorderPane root = new BorderPane();


        ObservableList<Books> bookList = FXCollections.observableArrayList();
        table = new TableView<>();
        TableColumn<Books, Integer> BookidCol = new TableColumn<>("BookID");
        BookidCol.setCellValueFactory(c -> c.getValue().bookIDProperty().asObject());

        TableColumn<Books, Integer> memberIDCol = new TableColumn<>("MemberID");
        memberIDCol.setCellValueFactory(cellData -> cellData.getValue().memberIDProperty().asObject());



        TableColumn<Books, String> titleCol = new TableColumn<>("Title");
        titleCol.setCellValueFactory(c -> c.getValue().titleProperty());

        TableColumn<Books, String> authorCol = new TableColumn<>("Author");
        authorCol.setCellValueFactory(c -> c.getValue().authorProperty());



        TableColumn<Books, Void> deleteCol = new TableColumn<>("Delete");

        table.getColumns().addAll(BookidCol, memberIDCol, titleCol, authorCol);

        data = FXCollections.observableArrayList(bookDAO.getAllBooks());
        table.setItems(data);
        
        TextField titleField = new TextField();
        titleField.setPromptText("Title");
        TextField authorField = new TextField();
        authorField.setPromptText("Author");
        Button addBtn = new Button("Add book");

        addBtn.setOnAction(e -> {
            String title = titleField.getText();
            String author = authorField.getText();

            if (!title.isEmpty() && !author.isEmpty()) {
                int BookID = table.getItems().size() + 1;
                int MemberID = table.getItems().size() + 1;

                Books newBook = new Books(BookID, MemberID, title, author);
                bookDAO.addBook(title, author);
                table.getItems().add(newBook);
                titleField.clear();
                authorField.clear();
            }
        });

        TextField bookIDField = new TextField();
        bookIDField.setPromptText("BookID");
        TextField memberIDField = new TextField();
        memberIDField.setPromptText("MemberID");
        Button borrowBtn = new Button("Borrow Book");
        borrowBtn.setOnAction(e -> {
            int bookId = Integer.parseInt(bookIDField.getText());
            int memberId = Integer.parseInt(memberIDField.getText());

            bookDAO.borrowBook(bookId, memberId);

            // Refresh table
            data.setAll(bookDAO.getAllBooks());
        });


//        Button deleteBtn = new Button("Delete book");
//        deleteBtn.setOnAction(e -> {
//            Books selected = table.getSelectionModel().getSelectedItem();
//            if (selected != null) {
//                bookDAO.deleteBook(selected.getBookID());
//                bookList.remove(selected);
//            } else {
//                Alert alert = new Alert(Alert.AlertType.WARNING, "No book selected", ButtonType.OK);
//                alert.showAndWait();
//            }
//        });




        HBox form = new HBox(10, titleField, authorField, addBtn);
        form.setPadding(new Insets(10));
        root.setCenter(table);
        root.setTop(form);

        HBox form2 = new HBox(10, bookIDField, memberIDField, borrowBtn);
        root.setCenter(table);
        root.setBottom(form2);

        return root;
    }
}
