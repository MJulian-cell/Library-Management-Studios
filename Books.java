package model;
import javafx.beans.value.ObservableValue;
import model.Books;

import javafx.beans.property.*;

import java.util.Date;

public class Books {
    private IntegerProperty bookID;
    private StringProperty title;
    private StringProperty author;
    private final IntegerProperty memberID;


    public Books(int bookID, int memberID, String title, String author) {
        this.bookID = new SimpleIntegerProperty(bookID);
        this.title = new SimpleStringProperty(title);
        this.author = new SimpleStringProperty(author);
        this.memberID = new SimpleIntegerProperty(memberID);
    }



    // Getters
    public int getBookID() { return bookID.get(); }
    public String getTitle() { return title.get(); }
    public String getAuthor() { return author.get(); }
    public int getMemberID() {return memberID.get();}



    // Property getters (used by TableView)
    public IntegerProperty bookIDProperty() { return bookID; }
    public StringProperty titleProperty() { return title; }
    public StringProperty authorProperty() { return author; }
    public IntegerProperty memberIDProperty() {return memberID;}

    // Setters
    public void setBookID(int bookID) { this.bookID.set(bookID); }
    public void setTitle(String title) { this.title.set(title); }
    public void setAuthor(String author) { this.author.set(author); }
    public void setMemberID(int memberID) {this.memberID.set(memberID);}


}
