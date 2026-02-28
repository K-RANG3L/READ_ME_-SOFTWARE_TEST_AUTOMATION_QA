import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    @Test
    void testAddContactWorks() {
        ContactService service = new ContactService();
        Contact c = new Contact("1", "John", "Smith", "1234567890", "123 Main Street");

        service.addContact(c);

        assertNotNull(service.getContact("1"));
        assertEquals("John", service.getContact("1").getFirstName());
    }

    @Test
    void testAddDuplicateIdThrows() {
        ContactService service = new ContactService();
        service.addContact(new Contact("1", "John", "Smith", "1234567890", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
                service.addContact(new Contact("1", "Jane", "Doe", "0987654321", "456 Oak Ave")));
    }

    @Test
    void testDeleteContactWorks() {
        ContactService service = new ContactService();
        service.addContact(new Contact("1", "John", "Smith", "1234567890", "123 Main Street"));

        service.deleteContact("1");

        assertNull(service.getContact("1"));
    }

    @Test
    void testDeleteMissingContactThrows() {
        ContactService service = new ContactService();
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("999"));
    }

    @Test
    void testUpdateContactWorks() {
        ContactService service = new ContactService();
        service.addContact(new Contact("1", "John", "Smith", "1234567890", "123 Main Street"));

        service.updateContact("1", "Jane", "Doe", "0987654321", "456 Oak Ave");

        Contact updated = service.getContact("1");
        assertEquals("Jane", updated.getFirstName());
        assertEquals("Doe", updated.getLastName());
        assertEquals("0987654321", updated.getPhone());
        assertEquals("456 Oak Ave", updated.getAddress());
    }

    @Test
    void testUpdateNonexistentContactThrows() {
        ContactService service = new ContactService();
        assertThrows(IllegalArgumentException.class, () ->
                service.updateContact("999", "Jane", null, null, null));
    }
}
