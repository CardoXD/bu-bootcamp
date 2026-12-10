import java.util.*;

public class ContactManager {
    public static void main(String[] args) {
        HashMap<String, Contact> contacts = new HashMap<>();

        // Add five contacts to the map.
        contacts.put("Grace Hopper",
            new Contact("Grace Hopper", "+1 617 555 0102"));
        contacts.put("Ada Lovelace",
            new Contact("Ada Lovelace", "+1 617 555 0101"));
        contacts.put("Katherine Johnson",
            new Contact("Katherine Johnson", "+1 617 555 0103"));
        contacts.put("Alan Turing",
            new Contact("Alan Turing", "+1 617 555 0104"));
        contacts.put("Barbara Liskov",
            new Contact("Barbara Liskov", "+1 617 555 0105"));

        // Look up a known contact.
        System.out.println("=== Lookup: Ada Lovelace ===");
        Contact found = contacts.get("Ada Lovelace");
        if (found == null) {
            System.out.println("Contact not found.");
        } else {
            System.out.println(found);
        }

        // Test a name that is not in the map.
        System.out.println("\n=== Lookup: John Smith ===");
        Contact missing = contacts.get("John Smith");
        if (missing == null) {
            System.out.println("Contact not found.");
        } else {
            System.out.println(missing);
        }

        // Sort the contacts by name and print the list.
        ArrayList<Contact> sorted = new ArrayList<>(contacts.values());
        sorted.sort((a, b) -> a.getName().compareTo(b.getName()));

        System.out.println("\n=== All Contacts ===");
        for (Contact contact : sorted) {
            System.out.println(contact);
        }
    }
}
