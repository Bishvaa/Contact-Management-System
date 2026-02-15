import java.util.ArrayList;
import java.util.List;

public class ContactManager {
    private List<Contact> contacts;

    public ContactManager() {
        this.contacts = new ArrayList<>();
    }

    public boolean addContact(Contact contact) {
        if (getContactByPhone(contact.getPhoneNumber()) != null) {
            System.out.println("Error: Number already exists.");
            return false;
        }
        if (!isValidPhoneNumber(contact.getPhoneNumber())) {
            System.out.println("Error: Invalid phone number.");
            return false;
        }
        if (!isValidEmail(contact.getEmail())) {
            System.out.println("Error: Invalid email.");
            return false;
        }
        contacts.add(contact);
        System.out.println("Contact added.");
        return true;
    }

    public void viewContacts() {
        if (contacts.isEmpty()) {
            System.out.println("List is empty.");
            return;
        }
        System.out.println("\n--- Contacts ---");
        for (Contact c : contacts) {
            System.out.println(c);
        }
    }

    public boolean updateContact(String phoneNumber, String newName, String newEmail) {
        Contact c = getContactByPhone(phoneNumber);
        if (c == null) {
            System.out.println("Error: Not found.");
            return false;
        }

        if (newEmail != null && !newEmail.isEmpty() && !isValidEmail(newEmail)) {
            System.out.println("Error: Invalid email.");
            return false;
        }

        if (newName != null && !newName.isEmpty()) {
            c.setName(newName);
        }
        if (newEmail != null && !newEmail.isEmpty()) {
            c.setEmail(newEmail);
        }
        System.out.println("Updated successfully.");
        return true;
    }

    public boolean deleteContact(String phoneNumber) {
        Contact c = getContactByPhone(phoneNumber);
        if (c == null) {
            System.out.println("Error: Not found.");
            return false;
        }
        contacts.remove(c);
        System.out.println("Deleted successfully.");
        return true;
    }

    private Contact getContactByPhone(String phoneNumber) {
        for (Contact c : contacts) {
            if (c.getPhoneNumber().equals(phoneNumber)) {
                return c;
            }
        }
        return null;
    }

    private boolean isValidPhoneNumber(String phoneNumber) {
        return phoneNumber.matches("\\d+");
    }

    private boolean isValidEmail(String email) {
        return email.contains("@");
    }
}
