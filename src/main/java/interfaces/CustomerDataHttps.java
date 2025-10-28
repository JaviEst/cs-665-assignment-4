package interfaces;

import model.Customer;

/**
 * This interface represents the NEW SYSTEM's API for accessing customer data.
 * This is the TARGET interface in the Adapter pattern.
 * The new system uses HTTPS connections and REST API to retrieve customer data
 * from external servers.
 */
public interface CustomerDataHttps {
    
  /**
   * Prints customer information using the new system's format.
   * This method represents the new system's way of displaying customer data.
   * 
   * @param customerId The ID of the customer to print
   */
  void printCustomer(int customerId);
  
  /**
   * Retrieves customer data via HTTPS connection and REST API.
   * This method represents the new system's way of accessing customer data.
   * 
   * @param customerId The ID of the customer to retrieve
   * @return Customer object containing the customer's data
   */
  Customer getCustomerViaHttps(int customerId);
}