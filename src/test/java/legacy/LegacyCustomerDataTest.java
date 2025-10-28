package legacy;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;
import legacy.LegacyCustomerData;
import model.Customer;

public class LegacyCustomerDataTest {

  private LegacyCustomerData legacySystem;

  @Before
  public void setUp() {
    legacySystem = new LegacyCustomerData();
  }

  @Test
  public void testGetCustomerViaUsbValidId() {
    Customer customer = legacySystem.getCustomerViaUsb(1);

    assertNotNull("Customer should not be null", customer);
    assertEquals("Customer ID should match", 1, customer.getCustomerId());
    assertEquals("Customer name should match", "John Doe", customer.getName());
    assertEquals("Customer email should match", "john.doe@email.com", customer.getEmail());
    assertEquals("Customer address should match", "123 Main St, Boston, MA", customer.getAddress());
    assertEquals("Customer phone should match", "555-0101", customer.getPhoneNumber());
  }

  @Test
  public void testGetCustomerViaUsbInvalidId() {
    Customer customer = legacySystem.getCustomerViaUsb(999);

    assertNull("Customer should be null for invalid ID", customer);
  }

  @Test
  public void testGetCustomerViaUsbMultipleValidIds() {
    Customer customer1 = legacySystem.getCustomerViaUsb(1);
    Customer customer2 = legacySystem.getCustomerViaUsb(2);
    Customer customer3 = legacySystem.getCustomerViaUsb(3);

    assertNotNull("Customer 1 should not be null", customer1);
    assertNotNull("Customer 2 should not be null", customer2);
    assertNotNull("Customer 3 should not be null", customer3);

    assertEquals("Customer 1 ID should be 1", 1, customer1.getCustomerId());
    assertEquals("Customer 2 ID should be 2", 2, customer2.getCustomerId());
    assertEquals("Customer 3 ID should be 3", 3, customer3.getCustomerId());

    assertEquals("Customer 2 name should be Jane Smith", "Jane Smith", customer2.getName());
    assertEquals("Customer 3 name should be Bob Johnson", "Bob Johnson", customer3.getName());
  }

  @Test
  public void testPrintCustomerValidId() {
    try {
      legacySystem.printCustomer(1);
      // If no exception is thrown, test passes
      assertTrue("Print customer should complete without exception", true);
    } catch (Exception e) {
      fail("Print customer should not throw exception: " + e.getMessage());
    }
  }

  @Test
  public void testPrintCustomerInvalidId() {
    // Test printing customer with invalid ID (no exception should be thrown)
    try {
      legacySystem.printCustomer(999);
      // If no exception is thrown, test passes
      assertTrue("Print customer should complete without exception", true);
    } catch (Exception e) {
      fail("Print customer should not throw exception: " + e.getMessage());
    }
  }
}