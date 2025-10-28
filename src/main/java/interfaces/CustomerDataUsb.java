package interfaces;

import model.Customer;

/**
 * This interface represents the LEGACY SYSTEM's API for accessing customer data.
 * This is the ADAPTEE interface in the Adapter pattern.
 * The legacy system uses USB connections to access binary files on external disks
 * to retrieve customer data.
 */
public interface CustomerDataUsb {
    
  /**
   * Prints customer information using the legacy system's format.
   * This method represents the legacy system's way of displaying customer data.
   * 
   * @param customerId The ID of the customer to print
   */
  void printCustomer(int customerId);
  
  /**
   * Retrieves customer data via USB connection from binary files.
   * This method represents the legacy system's way of accessing customer data.
   * 
   * @param customerId The ID of the customer to retrieve
   * @return Customer object containing the customer's data
   */
  Customer getCustomerViaUsb(int customerId);
}