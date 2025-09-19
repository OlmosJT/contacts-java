package contacts;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Scanner;
import java.util.regex.Pattern;

public abstract class Contact implements Serializable {
    private static final long serialVersionUID = 1L;

    private String phoneNumber;
    private final LocalDateTime created;
    private LocalDateTime lastEdited;

    protected Contact(String phoneNumber) {
        this.phoneNumber = phoneNumber;
        this.created = LocalDateTime.now();
        this.lastEdited = this.created;
    }

    public abstract String getDisplayName();

    public abstract String getFullInfo();

    public abstract void editField(Scanner sc);

    protected static String formatField(String value) {
        return (value == null || value.isBlank()) ? "[no data]" : value;
    }

    public String getPhoneNumber() {
        return (phoneNumber == null || phoneNumber.isBlank()) ? "[no data]" : phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
        updateEditTime();
    }

    public LocalDateTime getCreated() {
        return created;
    }

    public LocalDateTime getLastEdited() {
        return lastEdited;
    }

    protected void updateEditTime() {
        this.lastEdited = LocalDateTime.now();
    }

    public String allFieldsString() {
        return getFullInfo().toLowerCase();
    }
}

