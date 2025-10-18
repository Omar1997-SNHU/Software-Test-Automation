package com.grandstrand.mobile_application;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {
	  private ContactService contactService;

	    @BeforeEach
	    public void setUp() {
	        contactService = new ContactService();
	    }

	    @Test
	    public void testAddContact() {
	        Contact contact = new Contact("1234567890", "John", "Doe", "5551234567", "123 Main St");
	        contactService.addContact(contact);
	        assertEquals(contact, contactService.getContact("1234567890"));
	    }

	    @Test
	    public void testAddContactWithUniqueId() {
	        Contact contact1 = new Contact("1234567890", "John", "Doe", "5551234567", "123 Main St");
	        Contact contact2 = new Contact("0987654321", "Jane", "Smith", "5559876543", "456 Oak Ave");
	        contactService.addContact(contact1);
	        contactService.addContact(contact2);
	        assertEquals(contact1, contactService.getContact("1234567890"));
	        assertEquals(contact2, contactService.getContact("0987654321"));
	    }

	    @Test
	    public void testAddContactWithDuplicateId() {
	        Contact contact1 = new Contact("1234567890", "John", "Doe", "5551234567", "123 Main St");
	        Contact contact2 = new Contact("1234567890", "Jane", "Smith", "5559876543", "456 Oak Ave");
	        contactService.addContact(contact1);
	        assertThrows(IllegalArgumentException.class, () -> {
	            contactService.addContact(contact2);
	        });
	    }

	    @Test
	    public void testAddNullContact() {
	        assertThrows(IllegalArgumentException.class, () -> {
	            contactService.addContact(null);
	        });
	    }

	    @Test
	    public void testDeleteContact() {
	        Contact contact = new Contact("1234567890", "John", "Doe", "5551234567", "123 Main St");
	        contactService.addContact(contact);
	        contactService.deleteContact("1234567890");
	        assertNull(contactService.getContact("1234567890"));
	    }

	    @Test
	    public void testDeleteNonExistentContact() {
	        assertThrows(IllegalArgumentException.class, () -> {
	            contactService.deleteContact("9999999999");
	        });
	    }

	    @Test
	    public void testDeleteContactWithNullId() {
	        assertThrows(IllegalArgumentException.class, () -> {
	            contactService.deleteContact(null);
	        });
	    }

	    @Test
	    public void testUpdateFirstName() {
	        Contact contact = new Contact("1234567890", "John", "Doe", "5551234567", "123 Main St");
	        contactService.addContact(contact);
	        contactService.updateFirstName("1234567890", "Jane");
	        assertEquals("Jane", contactService.getContact("1234567890").getFirstName());
	    }

	    @Test
	    public void testUpdateFirstNameWithInvalidId() {
	        assertThrows(IllegalArgumentException.class, () -> {
	            contactService.updateFirstName("9999999999", "Jane");
	        });
	    }

	    @Test
	    public void testUpdateLastName() {
	        Contact contact = new Contact("1234567890", "John", "Doe", "5551234567", "123 Main St");
	        contactService.addContact(contact);
	        contactService.updateLastName("1234567890", "Smith");
	        assertEquals("Smith", contactService.getContact("1234567890").getLastName());
	    }

	    @Test
	    public void testUpdateLastNameWithInvalidId() {
	        assertThrows(IllegalArgumentException.class, () -> {
	            contactService.updateLastName("9999999999", "Smith");
	        });
	    }

	    @Test
	    public void testUpdatePhone() {
	        Contact contact = new Contact("1234567890", "John", "Doe", "5551234567", "123 Main St");
	        contactService.addContact(contact);
	        contactService.updatePhone("1234567890", "5559876543");
	        assertEquals("5559876543", contactService.getContact("1234567890").getPhone());
	    }

	    @Test
	    public void testUpdatePhoneWithInvalidId() {
	        assertThrows(IllegalArgumentException.class, () -> {
	            contactService.updatePhone("9999999999", "5559876543");
	        });
	    }

	    @Test
	    public void testUpdateAddress() {
	        Contact contact = new Contact("1234567890", "John", "Doe", "5551234567", "123 Main St");
	        contactService.addContact(contact);
	        contactService.updateAddress("1234567890", "456 Oak Ave");
	        assertEquals("456 Oak Ave", contactService.getContact("1234567890").getAddress());
	    }

	    @Test
	    public void testUpdateAddressWithInvalidId() {
	        assertThrows(IllegalArgumentException.class, () -> {
	            contactService.updateAddress("9999999999", "456 Oak Ave");
	        });
	    }
}
