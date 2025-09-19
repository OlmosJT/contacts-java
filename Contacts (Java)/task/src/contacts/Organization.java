package contacts;

import java.util.Scanner;

public class Organization extends Contact {
    private static final long serialVersionUID = 1L;

    private String name;
    private String address;

    public Organization(String name, String address, String phoneNumber) {
        super(phoneNumber);
        this.name = name;
        this.address = address;
    }

    @Override
    public String getDisplayName() {
        return formatField(name);
    }

    @Override
    public String getFullInfo() {
        return "Organization name: " + formatField(name) + "\n" +
                "Address: " + formatField(address) + "\n" +
                "Number: " + getPhoneNumber() + "\n" +
                "Time created: " + getCreated() + "\n" +
                "Time last edit: " + getLastEdited();
    }

    @Override
    public void editField(Scanner sc) {
        System.out.print("Select a field (name, address, number): ");
        String field = sc.nextLine();
        switch (field) {
            case "name" -> {
                System.out.print("Enter name: ");
                this.name = sc.nextLine();
            }
            case "address" -> {
                System.out.print("Enter address: ");
                this.address = sc.nextLine();
            }
            case "number" -> {
                System.out.print("Enter number: ");
                setPhoneNumber(sc.nextLine());
            }
            default -> {
                System.out.println("Unknown field!");
                return;
            }
        }
        updateEditTime();
        System.out.println("Saved");
    }
}
