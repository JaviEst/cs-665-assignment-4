package adapter;

import interfaces.CustomerDataHttps;
import interfaces.CustomerDataUsb;
import model.Customer;

/**
 * This is the ADAPTER class that implements the Adapter pattern.
 * The CustomerDataAdapter allows the legacy USB-based system to be used
 * through the new HTTPS-based interface. This adapter "wraps" the legacy
 * system and translates calls from the new interface to the legacy interface.
 * This class is the core of the Adapter pattern implementation:
 * - Target: CustomerDataHttps (new system interface)
 * - Adaptee: CustomerDataUsb (legacy system interface)
 * - Adapter: CustomerDataAdapter (this class)
 */
public class CustomerDataAdapter implements CustomerDataHttps {
    
  // Reference to the legacy system (adaptee)
  private CustomerDataUsb legacySystem;
  
  /**
   * Constructor that takes the legacy system as a parameter.
   * This follows the object adapter pattern (composition over inheritance).
   * 
   * @param legacySystem The legacy system that needs to be adapted
   */
  public CustomerDataAdapter(CustomerDataUsb legacySystem) {
    this.legacySystem = legacySystem;
  }
  
  /**
   * Implements the new system's printCustomer method by delegating
   * to the legacy system's printCustomer method.
   * This method translates the new interface call to the legacy interface call.
   * 
   * @param customerId The ID of the customer to print
   */
  @Override
  public void printCustomer(int customerId) {
    System.out.println("ADAPTER: Translating HTTPS request to USB request...");
    
    // Delegate to the legacy system
    legacySystem.printCustomer(customerId);
    
    System.out.println("ADAPTER: Successfully adapted legacy system response to HTTPS format");
  }
  
  /**
   * Implements the new system's getCustomerViaHttps method by delegating
   * to the legacy system's getCustomerViaUsb method.
   * This method translates the new interface call to the legacy interface call
   * and returns the same Customer object.
   * 
   * @param customerId The ID of the customer to retrieve
   * @return Customer object retrieved from the legacy system
   */
  @Override
  public Customer getCustomerViaHttps(int customerId) {
    System.out.println("ADAPTER: Converting HTTPS request to USB-based data retrieval...");
    
    // Delegate to the legacy system and get the customer data
    Customer customer = legacySystem.getCustomerViaUsb(customerId);
    
    if (customer != null) {
      System.out.println("ADAPTER: Successfully retrieved customer data from legacy system");
      System.out.println("ADAPTER: Formatting data as if received via HTTPS/REST API");
    } else {
      System.out.println("ADAPTER: No customer data found in legacy system");
    }
    
    // Return the same customer object - no transformation needed for data structure
    return customer;
  }
}