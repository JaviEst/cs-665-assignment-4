package legacy;

import interfaces.CustomerDataUsb;
import java.util.HashMap;
import java.util.Map;
import model.Customer;

/**
 * This class represents the LEGACY SYSTEM implementation.
 * This is the ADAPTEE in the Adapter pattern.
 * It simulates the legacy system that connects to external disks via USB
 * and accesses binary files to retrieve customer data.
 */
public class LegacyCustomerData implements CustomerDataUsb {
    
  // Mock database to simulate legacy system data storage
  private static final Map<Integer, Customer> legacyDatabase = new HashMap<>();
  
  // Static block to initialize mock data
  static {
    legacyDatabase.put(1, new Customer(1, "John Doe", "john.doe@email.com", 
               "123 Main St, Boston, MA", "555-0101"));
    legacyDatabase.put(2, new Customer(2, "Jane Smith", "jane.smith@email.com", 
               "456 Oak Ave, Cambridge, MA", "555-0102"));
    legacyDatabase.put(3, new Customer(3, "Bob Johnson", "bob.johnson@email.com", 
               "789 Pine Rd, Somerville, MA", "555-0103"));
    legacyDatabase.put(4, new Customer(4, "Alice Williams", "alice.williams@email.com", 
               "321 Elm St, Newton, MA", "555-0104"));
    legacyDatabase.put(5, new Customer(5, "Charlie Brown", "charlie.brown@email.com", 
               "654 Maple Dr, Brookline, MA", "555-0105"));
  }
  
  /**
   * Prints customer information using the legacy system's format.
   * Simulates accessing data from USB-connected external disk.
   * 
   * @param customerId The ID of the customer to print
   */
  @Override
  public void printCustomer(int customerId) {
    System.out.println("LEGACY SYSTEM: Connecting to USB device...");
    System.out.println("LEGACY SYSTEM: Reading binary file for customer " + customerId);
    
    Customer customer = getCustomerViaUsb(customerId);
    if (customer != null) {
      System.out.println("LEGACY SYSTEM - Customer Data:");
      System.out.println("  ID: " + customer.getCustomerId());
      System.out.println("  Name: " + customer.getName());
      System.out.println("  Email: " + customer.getEmail());
      System.out.println("  Address: " + customer.getAddress());
      System.out.println("  Phone: " + customer.getPhoneNumber());
    } else {
      System.out.println("LEGACY SYSTEM: Customer not found in binary files");
    }
    
    System.out.println("LEGACY SYSTEM: Disconnecting USB device...");
  }
  
  /**
   * Retrieves customer data via USB connection from binary files.
   * Simulates the legacy system's method of data retrieval.
   * 
   * @param customerId The ID of the customer to retrieve
   * @return Customer object containing the customer's data, or null if not found
   */
  @Override
  public Customer getCustomerViaUsb(int customerId) {
    // Simulate USB connection and binary file reading
    System.out.println("LEGACY SYSTEM: Establishing USB connection...");
    System.out.println("LEGACY SYSTEM: Mounting external disk...");
    System.out.println("LEGACY SYSTEM: Reading binary file: customer_" + customerId + ".bin");
    
    Customer customer = legacyDatabase.get(customerId);
    
    if (customer != null) {
      System.out.println("LEGACY SYSTEM: Successfully read customer data from binary file");
    } else {
      System.out.println("LEGACY SYSTEM: Binary file not found for customer " + customerId);
    }
    
    return customer;
  }
}