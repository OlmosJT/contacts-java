package contacts;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class PhoneBook implements Serializable {
    private static final long serialVersionUID = 1L;
    private final List<Contact> contacts = new ArrayList<>();

    public void add(Contact c) {
        contacts.add(c);
        System.out.println("The record added.");
    }

    public int count() {
        return contacts.size();
    }

    public void list() {
        for (int i = 0; i < contacts.size(); i++) {
            System.out.println((i + 1) + ". " + contacts.get(i).getDisplayName());
        }
    }

    public Contact get(int index) {
        return contacts.get(index);
    }

    public void remove(int index) {
        contacts.remove(index);
        System.out.println("The record removed!");
    }

    public List<Contact> search(String query) {
        Pattern pattern = Pattern.compile(query, Pattern.CASE_INSENSITIVE);
        return contacts.stream()
                .filter(c -> pattern.matcher(c.allFieldsString()).find())
                .collect(Collectors.toList());
    }

    public List<Contact> all() {
        return contacts;
    }
}