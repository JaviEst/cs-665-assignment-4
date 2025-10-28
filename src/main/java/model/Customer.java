package model;

/**
 * Customer data model representing customer information.
 * This class encapsulates customer data that can be retrieved from both systems.
 */
public class Customer {
  private int customerId;
  private String name;
  private String email;
  private String address;
  private String phoneNumber;

  /**
   * Constructor for creating a Customer object.
   *
   * @param customerId  The unique identifier for the customer
   * @param name        The customer's full name
   * @param email       The customer's email address
   * @param address     The customer's physical address
   * @param phoneNumber The customer's phone number
   */
  public Customer(int customerId, String name, String email, String address, String phoneNumber) {
    this.customerId = customerId;
    this.name = name;
    this.email = email;
    this.address = address;
    this.phoneNumber = phoneNumber;
  }

  /**
   * Gets the customer ID.
   * 
   * @return The customer ID.
   */
  public int getCustomerId() {
    return customerId;
  }

  /**
   * Gets the customer's name.
   * 
   * @return The customer's name.
   */
  public String getName() {
    return name;
  }

  /**
   * Gets the customer's email address.
   * 
   * @return The customer's email address.
   */
  public String getEmail() {
    return email;
  }

  /**
   * Gets the customer's address.
   * 
   * @return The customer's address.
   */
  public String getAddress() {
    return address;
  }

  /**
   * Gets the customer's phone number.
   * 
   * @return The customer's phone number.
   */
  public String getPhoneNumber() {
    return phoneNumber;
  }

  /**
   * Sets the customer ID.
   * 
   * @param customerId The customer ID to set.
   */
  public void setCustomerId(int customerId) {
    this.customerId = customerId;
  }

  /**
   * Sets the customer's name.
   * 
   * @param name The customer's name to set.
   */
  public void setName(String name) {
    this.name = name;
  }

  /**
   * Sets the customer's email.
   * 
   * @param email The customer's email to set.
   */
  public void setEmail(String email) {
    this.email = email;
  }

  /**
   * Sets the customer's address.
   * 
   * @param address The customer's address to set.
   */
  public void setAddress(String address) {
    this.address = address;
  }

  /**
   * Sets the customer's phone number.
   * 
   * @param phoneNumber The customer's phone number to set.
   */
  public void setPhoneNumber(String phoneNumber) {
    this.phoneNumber = phoneNumber;
  }

  /**
   * Returns a string representation of the Customer object.
   * 
   * @return A string representation of the Customer object.
   */
  @Override
  public String toString() {
    return "Customer{"
            + "customerId=" + customerId
            + ", name='" + name + '\''
            + ", email='" + email + '\''
            + ", address='" + address + '\''
            + ", phoneNumber='" + phoneNumber + '\''
            + '}';
  }

  /**
   * Checks equality based on customer ID.
   * 
   * @param obj The object to compare with.
   * @return True if the objects are equal, false otherwise.
   */
  @Override
  public boolean equals(Object obj) {
    if (this == obj) {
      return true;
    }
    if (obj == null || getClass() != obj.getClass()) {
      return false;
    }
    Customer customer = (Customer) obj;
    return customerId == customer.customerId;
  }

  /**
   * Generates hash code based on customer ID.
   * 
   * @return The hash code.
   */
  @Override
  public int hashCode() {
    return Integer.hashCode(customerId);
  }
}