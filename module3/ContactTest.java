import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContactTest {
    private Contact contact;

    @BeforeEach
    void setUp() {
        contact = new Contact("Ada Lovelace", "+1 617 555 0101");
    }

    @Test
    void getName_returnsConstructorName() {
        assertEquals("Ada Lovelace", contact.getName());
    }

    @Test
    void getPhone_returnsConstructorPhone() {
        assertEquals("+1 617 555 0101", contact.getPhone());
    }

    @Test
    void toString_returnsFormattedContact() {
        assertEquals("Ada Lovelace | +1 617 555 0101", contact.toString());
    }

    @Test
    void constructor_differentValues_storesBothFields() {
        Contact other = new Contact("Grace Hopper", "+1 617 555 0102");
        assertEquals("Grace Hopper", other.getName());
        assertEquals("+1 617 555 0102", other.getPhone());
    }

    @Test
    void constructor_emptyStrings_preservesValues() {
        Contact empty = new Contact("", "");
        assertEquals("", empty.getName());
        assertEquals("", empty.getPhone());
    }

    @Test
    void constructor_sameNameDifferentPhones_keepsContactsIndependent() {
        Contact other = new Contact("Ada Lovelace", "+1 617 555 0199");
        assertNotSame(contact, other);
        assertEquals(contact.getName(), other.getName());
        assertEquals("+1 617 555 0101", contact.getPhone());
        assertEquals("+1 617 555 0199", other.getPhone());
    }
}
