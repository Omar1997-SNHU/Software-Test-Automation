package com.grandstrand.mobile_application;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactTest {
	 @Test
	    public void testContactCreation() {
	        Contact contact = new Contact("1234567890", "John", "Doe", "5551234567", "123 Main St");
	        assertEquals("1234567890", contact.getContactId());
	        assertEquals("John", contact.getFirstName());
	        assertEquals("Doe", contact.getLastName());
	        assertEquals("5551234567", contact.getPhone());
	        assertEquals("123 Main St", contact.getAddress());
	    }

	    @Test
	    public void testContactIdNotNull() {
	        assertThrows(IllegalArgumentException.class, () -> {
	            new Contact(null, "John", "Doe", "5551234567", "123 Main St");
	        });
	    }

	    @Test
	    public void testContactIdTooLong() {
	        assertThrows(IllegalArgumentException.class, () -> {
	            new Contact("12345678901", "John", "Doe", "5551234567", "123 Main St");
	        });
	    }

	    @Test
	    public void testFirstNameNotNull() {
	        assertThrows(IllegalArgumentException.class, () -> {
	            new Contact("1234567890", null, "Doe", "5551234567", "123 Main St");
	        });
	    }

	    @Test
	    public void testFirstNameTooLong() {
	        assertThrows(IllegalArgumentException.class, () -> {
	            new Contact("1234567890", "JohnJohnJohn", "Doe", "5551234567", "123 Main St");
	        });
	    }

	    @Test
	    public void testLastNameNotNull() {
	        assertThrows(IllegalArgumentException.class, () -> {
	            new Contact("1234567890", "John", null, "5551234567", "123 Main St");
	        });
	    }

	    @Test
	    public void testLastNameTooLong() {
	        assertThrows(IllegalArgumentException.class, () -> {
	            new Contact("1234567890", "John", "DoeDoeDoeDoe", "5551234567", "123 Main St");
	        });
	    }

	    @Test
	    public void testPhoneNotNull() {
	        assertThrows(IllegalArgumentException.class, () -> {
	            new Contact("1234567890", "John", "Doe", null, "123 Main St");
	        });
	    }

	    @Test
	    public void testPhoneNotExactly10Digits() {
	        assertThrows(IllegalArgumentException.class, () -> {
	            new Contact("1234567890", "John", "Doe", "555123456", "123 Main St");
	        });
	    }

	    @Test
	    public void testPhoneTooLong() {
	        assertThrows(IllegalArgumentException.class, () -> {
	            new Contact("1234567890", "John", "Doe", "55512345678", "123 Main St");
	        });
	    }

	    @Test
	    public void testAddressNotNull() {
	        assertThrows(IllegalArgumentException.class, () -> {
	            new Contact("1234567890", "John", "Doe", "5551234567", null);
	        });
	    }

	    @Test
	    public void testAddressTooLong() {
	        assertThrows(IllegalArgumentException.class, () -> {
	            new Contact("1234567890", "John", "Doe", "5551234567", 
	                       "123 Main Street, Apartment 456, Very Long Address");
	        });
	    }

	    @Test
	    public void testSetFirstName() {
	        Contact contact = new Contact("1234567890", "John", "Doe", "5551234567", "123 Main St");
	        contact.setFirstName("Jane");
	        assertEquals("Jane", contact.getFirstName());
	    }

	    @Test
	    public void testSetLastName() {
	        Contact contact = new Contact("1234567890", "John", "Doe", "5551234567", "123 Main St");
	        contact.setLastName("Smith");
	        assertEquals("Smith", contact.getLastName());
	    }

	    @Test
	    public void testSetPhone() {
	        Contact contact = new Contact("1234567890", "John", "Doe", "5551234567", "123 Main St");
	        contact.setPhone("5559876543");
	        assertEquals("5559876543", contact.getPhone());
	    }

	    @Test
	    public void testSetAddress() {
	        Contact contact = new Contact("1234567890", "John", "Doe", "5551234567", "123 Main St");
	        contact.setAddress("456 Oak Ave");
	        assertEquals("456 Oak Ave", contact.getAddress());
	    }
}
