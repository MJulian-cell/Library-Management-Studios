package ui;

import dao.MemberDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import model.Members;


public class MembersView {
    private TableView<Members> table;
    private ObservableList<Members> data;
    private MemberDAO memberDAO = new MemberDAO();

    public BorderPane getView() {
        BorderPane root = new BorderPane();

        ObservableList<Members> memberList = FXCollections.observableArrayList();
        table = new TableView<>();
        TableColumn<Members, Integer> idCol = new TableColumn<>("MemberID");
        idCol.setCellValueFactory(c -> c.getValue().memberIDProperty().asObject());

        TableColumn<Members, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(c -> c.getValue().nameProperty());

        TableColumn<Members, String> emailCol = new TableColumn<>("Email");
        emailCol.setCellValueFactory(c -> c.getValue().emailProperty());

        TableColumn<Members, String> phoneCol = new TableColumn<>("Phone");
        phoneCol.setCellValueFactory(c -> c.getValue().phoneProperty());

        table.getColumns().addAll(idCol, nameCol, emailCol, phoneCol);

        data = FXCollections.observableArrayList(memberDAO.getAllMembers());
        table.setItems(data);

        TextField nameField = new TextField();
        nameField.setPromptText("Name");
        TextField emailField = new TextField();
        emailField.setPromptText("Email");
        TextField phoneField = new TextField();
        phoneField.setPromptText("Phone");
        Button addBtn = new Button("Add member");

        addBtn.setOnAction(e -> {
            String name = nameField.getText();
            String email = emailField.getText();
            String phone = phoneField.getText();
            if (!name.isEmpty() && !email.isEmpty() && !phone.isEmpty()) {
                int id = table.getItems().size() + 1;
                Members newMember = new Members(id, name, email, phone);
                table.getItems().add(newMember);
                memberDAO.addMember(name, email, phone);
                nameField.clear();
                emailField.clear();
                phoneField.clear();
            }
        });

        HBox form = new HBox(10, nameField, emailField, phoneField, addBtn);
        form.setPadding(new Insets(10));
        root.setCenter(table);
        root.setBottom(form);

        return root;
    }
}