import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactTest {

    @Test
    void testValidContactCreation() {
        Contact contact = new Contact("12345", "John", "Doe", "1234567890", "123 Main Street");
        assertEquals("12345", contact.getContactId());
        assertEquals("John", contact.getFirstName());
        assertEquals("Doe", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Main Street", contact.getAddress());
    }

    @Test
    void testContactIdTooLongThrows() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("12345678901", "John", "Doe", "1234567890", "123 Main Street"));
    }

    @Test
    void testFirstNameNullThrows() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("12345", null, "Doe", "1234567890", "123 Main Street"));
    }

    @Test
    void testLastNameTooLongThrows() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("12345", "John", "ABCDEFGHIJK", "1234567890", "123 Main Street"));
    }

    @Test
    void testPhoneNotTenDigitsThrows() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("12345", "John", "Doe", "123", "123 Main Street"));
    }

    @Test
    void testAddressTooLongThrows() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("12345", "John", "Doe", "1234567890",
                        "This address is definitely longer than thirty characters"));
    }

    @Test
    void testSettersWork() {
        Contact contact = new Contact("12345", "John", "Doe", "1234567890", "123 Main Street");

        contact.setFirstName("Jane");
        contact.setLastName("Smith");
        contact.setPhone("0987654321");
        contact.setAddress("456 Oak Ave");

        assertEquals("Jane", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("0987654321", contact.getPhone());
        assertEquals("456 Oak Ave", contact.getAddress());
    }
}
