package model;

import org.junit.Test;
import org.junit.Assert;
import model.Customer;

public class CustomerTest {

  @Test
  public void testCustomerCreation() {
    Customer customer = new Customer(1, "John Doe", "john.doe@email.com", 
        "123 Main St", "555-0101");

    Assert.assertEquals(1, customer.getCustomerId());
    Assert.assertEquals("John Doe", customer.getName());
    Assert.assertEquals("john.doe@email.com", customer.getEmail());
    Assert.assertEquals("123 Main St", customer.getAddress());
    Assert.assertEquals("555-0101", customer.getPhoneNumber());
  }

  @Test
  public void testCustomerSettersAndGetters() {
    Customer customer = new Customer(1, "John Doe", "john.doe@email.com", 
        "123 Main St", "555-0101");

    customer.setCustomerId(2);
    customer.setName("Jane Smith");
    customer.setEmail("jane.smith@email.com");
    customer.setAddress("456 Oak Ave");
    customer.setPhoneNumber("555-0102");

    Assert.assertEquals(2, customer.getCustomerId());
    Assert.assertEquals("Jane Smith", customer.getName());
    Assert.assertEquals("jane.smith@email.com", customer.getEmail());
    Assert.assertEquals("456 Oak Ave", customer.getAddress());
    Assert.assertEquals("555-0102", customer.getPhoneNumber());
  }

  @Test
  public void testCustomerEquals() {
    Customer customer1 = new Customer(1, "John Doe", "john.doe@email.com", 
        "123 Main St", "555-0101");
    Customer customer2 = new Customer(1, "Different Name", "different@email.com", 
        "Different Address", "555-9999");
    Customer customer3 = new Customer(2, "John Doe", "john.doe@email.com", 
        "123 Main St", "555-0101");

    // Same ID should be equal
    Assert.assertTrue(customer1.equals(customer2));
    
    // Different ID should not be equal
    Assert.assertFalse(customer1.equals(customer3));
    
    // Null comparison
    Assert.assertFalse(customer1.equals(null));
    
    // Self comparison
    Assert.assertTrue(customer1.equals(customer1));
  }

  @Test
  public void testCustomerHashCode() {
    Customer customer1 = new Customer(1, "John Doe", "john.doe@email.com", 
        "123 Main St", "555-0101");
    Customer customer2 = new Customer(1, "Different Name", "different@email.com", 
        "Different Address", "555-9999");
    Customer customer3 = new Customer(2, "John Doe", "john.doe@email.com", 
        "123 Main St", "555-0101");

    // Same ID should have same hash code
    Assert.assertEquals(customer1.hashCode(), customer2.hashCode());
    
    // Different ID should have different hash code
    Assert.assertNotEquals(customer1.hashCode(), customer3.hashCode());
  }

  @Test
  public void testCustomerToString() {
    Customer customer = new Customer(1, "John Doe", "john.doe@email.com", 
        "123 Main St", "555-0101");

    String expectedString = "Customer{customerId=1, name='John Doe', " +
        "email='john.doe@email.com', address='123 Main St', phoneNumber='555-0101'}";
    
    Assert.assertEquals(expectedString, customer.toString());
  }
}