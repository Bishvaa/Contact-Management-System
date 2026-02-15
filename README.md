# Contact Management System

## How to Run
1.  Open a terminal in the project directory: `c:\Users\Bishvaa\Desktop\Contact`
2.  Compile the Java files:
    ```bash
    javac Main.java Contact.java ContactManager.java
    ```
3.  Run the application:
    ```bash
    java Main
    ```

## How to Use
-   **Add New Contact**: Select option `1`, then enter Name, Phone Number, and Email.
-   **View All Contacts**: Select option `2` to see the list of saved contacts.
-   **Update Contact**: Select option `3`, enter the phone number of the contact to update, then enter new details (press Enter to skip fields).
-   **Delete Contact**: Select option `4`, enter the phone number of the contact to remove.
-   **Exit**: Select option `5` to close the program.

## Note
-   Phone numbers must be digits only.
-   Emails must contain an '@' symbol.
-   Duplicate phone numbers are not allowed.
