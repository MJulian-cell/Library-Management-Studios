package model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Members {
    private IntegerProperty memberID;
    private StringProperty name;
    private StringProperty email;
    private StringProperty phone;

    // Default constructor (needed for flexibility)
    public Members() {
    }

    // Parameterized constructor
    public Members(int memberID, String name, String email, String phone) {
        this.memberID = new SimpleIntegerProperty(memberID);
        this.name = new SimpleStringProperty(name);
        this.email = new SimpleStringProperty(email);
        this.phone = new SimpleStringProperty(phone);
    }

    public Members( String name, String email, String phone) {
        this.name = new SimpleStringProperty(name);
        this.email = new SimpleStringProperty(email);
        this.phone = new SimpleStringProperty(phone);
    }



    // Getters and setters

    public int getMemberID() {
        return memberID.get();
    }

    public IntegerProperty memberIDProperty() {
        return memberID;
    }

    public String getName() {
        return name.get();
    }

    public StringProperty nameProperty() {
        return name;
    }

    public String getEmail() {
        return email.get();
    }

    public StringProperty emailProperty() {
        return email;
    }

    public String getPhone() {
        return phone.get();
    }

    public StringProperty phoneProperty() {
        return phone;
    }

    public void setMemberID(int memberID) {
        this.memberID.set(memberID);
    }

    public void setName(String name) {
        this.name.set(name);
    }

    public void setEmail(String email) {
        this.email.set(email);
    }

    public void setPhone(String phone) {
        this.phone.set(phone);
    }
}
