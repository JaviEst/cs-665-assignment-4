package integration;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;
import adapter.CustomerDataAdapter;
import legacy.LegacyCustomerData;
import interfaces.CustomerDataHttps;
import model.Customer;
import newsystem.NewCustomerDataSystem;

/**
 * Integration test class for the complete Adapter pattern implementation.
 * Tests the integration between all components and demonstrates the 
 * effectiveness of the adapter pattern in allowing the legacy system
 * to work with the new system's interface.
 */
public class AdapterPatternIntegrationTest {

  private LegacyCustomerData legacySystem;
  private NewCustomerDataSystem newSystem;
  private CustomerDataAdapter adapter;

  @Before
  public void setUp() {
    legacySystem = new LegacyCustomerData();
    newSystem = new NewCustomerDataSystem();
    adapter = new CustomerDataAdapter(legacySystem);
  }

  @Test
  public void testPolymorphicBehavior() {
    CustomerDataHttps[] systems = {
        newSystem,
        adapter
    };

    for (CustomerDataHttps system : systems) {
      Customer customer = system.getCustomerViaHttps(1);
      assertNotNull("Customer should not be null for any system", customer);
      assertEquals("Customer ID should be 1", 1, customer.getCustomerId());
      assertEquals("Customer name should be John Doe", "John Doe", customer.getName());
    }
  }

  @Test
  public void testDataConsistencyBetweenSystems() {
    Customer newSystemCustomer = newSystem.getCustomerViaHttps(2);
    Customer adapterCustomer = adapter.getCustomerViaHttps(2);
    Customer legacyCustomer = legacySystem.getCustomerViaUsb(2);

    assertNotNull("New system customer should not be null", newSystemCustomer);
    assertNotNull("Adapter customer should not be null", adapterCustomer);
    assertNotNull("Legacy customer should not be null", legacyCustomer);

    // All should have the same data
    assertEquals("All systems should return same customer ID", 
        newSystemCustomer.getCustomerId(), adapterCustomer.getCustomerId());
    assertEquals("All systems should return same customer ID", 
        legacyCustomer.getCustomerId(), adapterCustomer.getCustomerId());

    assertEquals("All systems should return same customer name", 
        newSystemCustomer.getName(), adapterCustomer.getName());
    assertEquals("All systems should return same customer name", 
        legacyCustomer.getName(), adapterCustomer.getName());
  }

  @Test
  public void testAdapterAllowsLegacySystemIntegration() {    
    // This method simulates a client that expects the new interface
    CustomerDataHttps clientInterface = adapter;
    
    // Client can now use legacy system through new interface without knowing it's legacy
    Customer customer = clientInterface.getCustomerViaHttps(3);
    
    assertNotNull("Customer should be retrieved through adapter", customer);
    assertEquals("Customer should be Bob Johnson", "Bob Johnson", customer.getName());
    
    // Verify it's the same data that would come from direct legacy access
    Customer directLegacy = legacySystem.getCustomerViaUsb(3);
    assertEquals("Data should match direct legacy access", 
        directLegacy.getName(), customer.getName());
  }

  @Test
  public void testPrintMethodsWork() {
    try {
      newSystem.printCustomer(1);
      adapter.printCustomer(1);
      legacySystem.printCustomer(1);
      
      // Also test with invalid IDs
      newSystem.printCustomer(999);
      adapter.printCustomer(999);
      legacySystem.printCustomer(999);
      
      assertTrue("All print methods should complete without exception", true);
    } catch (Exception e) {
      fail("Print methods should not throw exceptions: " + e.getMessage());
    }
  }

  @Test
  public void testAdapterPatternSolvesProblem() {    
    // Before adapter: Legacy system uses USB interface
    Customer legacyResult = legacySystem.getCustomerViaUsb(1);
    assertNotNull("Legacy system should work with USB interface", legacyResult);
    
    // After adapter: Legacy system can now be used with HTTPS interface
    CustomerDataHttps adaptedLegacy = new CustomerDataAdapter(legacySystem);
    Customer adaptedResult = adaptedLegacy.getCustomerViaHttps(1);
    assertNotNull("Legacy system should now work with HTTPS interface", adaptedResult);
    
    // Data should be the same
    assertEquals("Results should be identical", legacyResult.getName(), adaptedResult.getName());
    assertEquals("Results should be identical", legacyResult.getEmail(), adaptedResult.getEmail());
  }
}