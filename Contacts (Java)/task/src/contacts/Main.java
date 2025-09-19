package contacts;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String filename = args.length > 0 ? args[0] : null;
        PhoneBook phoneBook = (filename != null) ? Storage.load(filename) : new PhoneBook();

        while (true) {
            System.out.print("[menu] Enter action (add, list, search, count, exit): ");
            String action = sc.nextLine();

            switch (action) {
                case "add" -> {
                    System.out.print("Enter the type (person, organization): ");
                    String type = sc.nextLine();
                    if ("person".equals(type)) {
                        System.out.print("Enter name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter surname: ");
                        String surname = sc.nextLine();
                        System.out.print("Enter birth date: ");
                        String birth = sc.nextLine();
                        System.out.print("Enter gender (M, F): ");
                        String gender = sc.nextLine();
                        System.out.print("Enter number: ");
                        String number = sc.nextLine();
                        phoneBook.add(new Person(name, surname, birth, gender, number));
                    } else if ("organization".equals(type)) {
                        System.out.print("Enter organization name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter address: ");
                        String address = sc.nextLine();
                        System.out.print("Enter number: ");
                        String number = sc.nextLine();
                        phoneBook.add(new Organization(name, address, number));
                    } else {
                        System.out.println("Wrong type!");
                    }
                    if (filename != null) Storage.save(phoneBook, filename);
                }
                case "list" -> {
                    phoneBook.list();
                    System.out.println(); // Add blank line before [list] prompt
                    System.out.print("[list] Enter action ([number], back): ");
                    String act = sc.nextLine();
                    if (!"back".equals(act)) {
                        try {
                            int idx = Integer.parseInt(act) - 1;
                            Contact contact = phoneBook.get(idx);
                            System.out.println(contact.getFullInfo());
                            recordMenu(sc, phoneBook, contact, idx, filename);
                        } catch (Exception e) {
                            System.out.println("Invalid record number!");
                        }
                    }
                }
                case "search" -> {
                    while (true) {
                        System.out.print("Enter search query: ");
                        String query = sc.nextLine();
                        List<Contact> results = phoneBook.search(query);
                        System.out.println("Found " + results.size() + " results:");
                        for (int i = 0; i < results.size(); i++) {
                            System.out.println((i + 1) + ". " + results.get(i).getDisplayName());
                        }
                        System.out.println();

                        System.out.print("[search] Enter action ([number], back, again): ");
                        String act = sc.nextLine();
                        if ("back".equals(act)) {
                            break;
                        } else if ("again".equals(act)) {
                            continue;
                        } else {
                            try {
                                int idx = Integer.parseInt(act) - 1;
                                Contact contact = results.get(idx);
                                System.out.println(contact.getFullInfo());
                                int realIndex = phoneBook.all().indexOf(contact);
                                recordMenu(sc, phoneBook, contact, realIndex, filename);
                                break;
                            } catch (Exception e) {
                                System.out.println("Invalid record number!");
                            }
                        }
                    }
                }
                case "count" -> System.out.println("The Phone Book has " + phoneBook.count() + " records.");
                case "exit" -> {
                    return;
                }
                default -> System.out.println("Unknown action.");
            }

            System.out.println();
        }
    }

    private static void recordMenu(Scanner sc, PhoneBook phoneBook, Contact contact, int index, String filename) {
        while (true) {
            System.out.println();
            System.out.print("[record] Enter action (edit, delete, menu): ");
            String action = sc.nextLine();
            switch (action) {
                case "edit" -> {
                    contact.editField(sc); // This method already prints "Saved"
                    if (filename != null) Storage.save(phoneBook, filename);
                    System.out.println(contact.getFullInfo());
                }
                case "delete" -> {
                    try {
                        phoneBook.remove(index);
                        if (filename != null) Storage.save(phoneBook, filename);
                        return;
                    } catch (IndexOutOfBoundsException e) {
                        System.out.println("Invalid index!");
                    }
                }
                case "menu" -> {
                    return;
                }
                default -> System.out.println("Unknown action.");
            }
        }
    }
}