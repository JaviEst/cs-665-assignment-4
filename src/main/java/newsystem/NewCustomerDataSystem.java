package newsystem;

import interfaces.CustomerDataHttps;
import java.util.HashMap;
import java.util.Map;
import model.Customer;

/**
 * This class represents the NEW SYSTEM implementation.
 * This class demonstrates how the new system would normally work
 * when accessing customer data via HTTPS and REST API.
 * This is a concrete implementation of the target interface.
 */
public class NewCustomerDataSystem implements CustomerDataHttps {
    
  // Mock database to simulate new system data storage
  private static final Map<Integer, Customer> newSystemDatabase = new HashMap<>();
  
  // Static block to initialize mock data
  static {
    newSystemDatabase.put(1, new Customer(1, "John Doe", "john.doe@email.com",
                  "123 Main St, Boston, MA", "555-0101"));
    newSystemDatabase.put(2, new Customer(2, "Jane Smith", "jane.smith@email.com",
                  "456 Oak Ave, Cambridge, MA", "555-0102"));
    newSystemDatabase.put(3, new Customer(3, "Bob Johnson", "bob.johnson@email.com",
                  "789 Pine Rd, Somerville, MA", "555-0103"));
    newSystemDatabase.put(4, new Customer(4, "Alice Williams", "alice.williams@email.com",
                  "321 Elm St, Newton, MA", "555-0104"));
    newSystemDatabase.put(5, new Customer(5, "Charlie Brown", "charlie.brown@email.com",
                  "654 Maple Dr, Brookline, MA", "555-0105"));
  }
  
  /**
   * Prints customer information using the new system's format.
   * Simulates accessing data via HTTPS and REST API.
   * 
   * @param customerId The ID of the customer to print
   */
  @Override
  public void printCustomer(int customerId) {
    System.out.println("NEW SYSTEM: Establishing HTTPS connection...");
    System.out.println("NEW SYSTEM: Sending REST API request for customer " + customerId);
    
    Customer customer = getCustomerViaHttps(customerId);
    if (customer != null) {
      System.out.println("NEW SYSTEM - Customer Data:");
      System.out.println("  ID: " + customer.getCustomerId());
      System.out.println("  Name: " + customer.getName());
      System.out.println("  Email: " + customer.getEmail());
      System.out.println("  Address: " + customer.getAddress());
      System.out.println("  Phone: " + customer.getPhoneNumber());
    } else {
      System.out.println("NEW SYSTEM: Customer not found via REST API");
    }
    
    System.out.println("NEW SYSTEM: Closing HTTPS connection...");
  }
  
  /**
   * Retrieves customer data via HTTPS connection and REST API.
   * Simulates the new system's method of data retrieval.
   * 
   * @param customerId The ID of the customer to retrieve
   * @return Customer object containing the customer's data, or null if not found
   */
  @Override
  public Customer getCustomerViaHttps(int customerId) {
    // Simulate HTTPS connection and REST API call
    System.out.println("NEW SYSTEM: Opening HTTPS connection to server...");
    System.out.println("NEW SYSTEM: Sending GET request to /api/customers/" + customerId);
    
    Customer customer = newSystemDatabase.get(customerId);
    
    if (customer != null) {
      System.out.println("NEW SYSTEM: Received JSON response with customer data");
    } else {
      System.out.println("NEW SYSTEM: Received 404 - Customer not found");
    }
    
    return customer;
  }
}