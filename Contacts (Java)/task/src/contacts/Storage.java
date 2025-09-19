package contacts;

import java.io.*;

public final class Storage {
    private Storage() {}

    public static void save(PhoneBook pb, String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(pb);
        } catch (IOException e) {
            System.out.println("Error saving: " + e.getMessage());
        }
    }

    public static PhoneBook load(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return (PhoneBook) ois.readObject();
        } catch (FileNotFoundException e) {
            // file doesn't exist -> return empty phonebook
            return new PhoneBook();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading: " + e.getMessage());
            return new PhoneBook();
        }
    }
}
