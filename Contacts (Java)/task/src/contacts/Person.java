package contacts;

import java.time.LocalDate;
import java.util.Scanner;

public class Person extends Contact {
    private static final long serialVersionUID = 1L;

    private String name;
    private String surname;
    private String birthDate;
    private String gender;

    public Person(String name, String surname, String birthDate, String gender, String phoneNumber) {
        super(phoneNumber);
        this.name = name;
        this.surname = surname;
        // keep raw values; printing will transform blank/null to [no data]
        this.birthDate = birthDate;
        this.gender = gender;
    }

    @Override
    public String getDisplayName() {
        return formatField(name) + " " + formatField(surname);
    }

    @Override
    public String getFullInfo() {
        return "Name: " + formatField(name) + "\n" +
                "Surname: " + formatField(surname) + "\n" +
                "Birth date: " + formatField(birthDate) + "\n" +
                "Gender: " + formatField(gender) + "\n" +
                "Number: " + getPhoneNumber() + "\n" +
                "Time created: " + getCreated() + "\n" +
                "Time last edit: " + getLastEdited();
    }

    @Override
    public void editField(Scanner sc) {
        System.out.print("Select a field (name, surname, birth, gender, number): ");
        String field = sc.nextLine();
        switch (field) {
            case "name" -> {
                System.out.print("Enter name: ");
                this.name = sc.nextLine();
            }
            case "surname" -> {
                System.out.print("Enter surname: ");
                this.surname = sc.nextLine();
            }
            case "birth" -> {
                System.out.print("Enter birth date: ");
                this.birthDate = sc.nextLine();
            }
            case "gender" -> {
                System.out.print("Enter gender (M, F): ");
                this.gender = sc.nextLine();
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