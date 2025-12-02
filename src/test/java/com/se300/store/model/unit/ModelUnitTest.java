package com.se300.store.model.unit;

import com.se300.store.model.*;

import org.eclipse.tags.shaded.org.apache.bcel.generic.INEG;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.sql.Date;
import java.util.HashMap;

/**
 * The ModelUnitTest class contains unit tests for various models used in the Smart Store application.
 * It includes tests for creation, basic operations, and validation of models and enums utilized in the system.
 */
@DisplayName("Model Unit Tests")
public class ModelUnitTest {

    //TODO: Implement Unit Tests for the Smart Store Models

    @Test
    @DisplayName("Test User model creation and getters/setters")
    public void testUserModel() {
        User user = new User();
        user.setEmail("john.doe@example.com");
        user.setPassword("password123");
        user.setName("John Doe");
        
        assertEquals("john.doe@example.com", user.getEmail(), "Email should match");
        assertEquals("password123", user.getPassword(), "Last name should match");
        assertEquals("John Doe", user.getName(), "Name should match");
        
        System.out.println("[DEBUG_LOG] User model test passed");
    }

    @Test
    @DisplayName("Test Product model creation and getters/setters")
    public void testProductModel() {
        Temperature initialTemperature = Temperature.frozen;
        Temperature testTemperature = Temperature.ambient;

        Product product = new Product("1", "initialProduct","initialDescription",
         "initialSize", "initialCategory", 10.0, initialTemperature);
        assertEquals("1", product.getId(), "ID should match");
        assertEquals("initialProduct", product.getName(), "Name should match");
        assertEquals("initialDescription", product.getDescription(), "Description should match");
        assertEquals("initialSize", product.getSize(), "Size should match");
        assertEquals("initialCategory", product.getCategory(), "Category should match");
        assertEquals(10.0, product.getPrice(), "Price should match");
        assertEquals(initialTemperature, product.getTemperature(), "Temperature should match");
        

        product.setId("2");
        product.setName("testProduct");
        product.setDescription("testDescription");
        product.setSize("testSize");
        product.setCategory("testCategory");
        product.setPrice(1.0);
        product.setTemperature(testTemperature);
        
        assertEquals("2", product.getId(), "ID should match");
        assertEquals("testProduct", product.getName(), "Name should match");
        assertEquals("testDescription", product.getDescription(), "Description should match");
        assertEquals("testSize", product.getSize(), "Size should match");
        assertEquals("testCategory", product.getCategory(), "Category should match");
        assertEquals(1.0, product.getPrice(), "Price should match");
        assertEquals(testTemperature, product.getTemperature(), "Temperature should match");

        assertEquals("Product{" +
        "id='" + "2" + '\'' +
        ", name='" + "testProduct" + '\'' +
        ", description='" + "testDescription" + '\'' +
        ", size='" + "testSize" + '\'' +
        ", category='" + "testCategory" + '\'' +
        ", price=" + 1.0 +
        ", temperature=" + testTemperature +
        '}', product.toString());
        
        System.out.println("[DEBUG_LOG] User model test passed");
    }

    @Test
    @DisplayName("Test Customer model creation and getters/setters")
    public void testCustomerModel() {
        CustomerType initialType = CustomerType.guest;
        CustomerType testType = CustomerType.guest;

        CustomerAgeGroup testAgeGroup = CustomerAgeGroup.adult;
        StoreLocation testStoreLocation = new StoreLocation("testStoreID", "testAisleID");
        Date testLastSeen = new Date(0);
        Basket testBasket = new Basket(null);

        Customer customer = new Customer("1", "initialFirstName", "initialLastName",
        initialType, "initialEmail@example.com", "initialAccountAddress");

        assertEquals("1", customer.getId(), "ID should match");
        assertEquals("initialFirstName", customer.getFirstName(), "First Name should match");
        assertEquals("initialLastName", customer.getLastName(), "Last Name should match");
        assertEquals(initialType, customer.getType(), "Type should match");
        assertEquals("initialEmail@example.com", customer.getEmail(), "Email should match");
        assertEquals("initialAccountAddress", customer.getAccountAddress(), "Account Address should match");
    
        customer.setId("2");
        customer.setFirstName("testFirstName");
        customer.setLastName("testLastName");
        customer.setType(testType);
        customer.setEmail("testEmail@example.com");
        customer.setAccountAddress("testAccountAddress");
        customer.setAgeGroup(testAgeGroup);
        customer.setStoreLocation(testStoreLocation);
        customer.setLastSeen(testLastSeen);
        customer.assignBasket(testBasket);
        
        assertEquals("2", customer.getId(), "ID should match");
        assertEquals("testFirstName", customer.getFirstName(), "First Name should match");
        assertEquals("testLastName", customer.getLastName(), "Last Name should match");
        assertEquals(testType, customer.getType(), "Type should match");
        assertEquals("testEmail@example.com", customer.getEmail(), "Email should match");
        assertEquals("testAccountAddress", customer.getAccountAddress(), "Account Address should match");
        assertEquals(testAgeGroup, customer.getAgeGroup());
        assertEquals(testStoreLocation, customer.getStoreLocation());
        assertEquals(testLastSeen, customer.getLastSeen());
        assertEquals(testBasket, customer.getBasket());
        assertEquals("Customer{" +
                "id='" + "2" + '\'' +
                ", firstName='" + "testFirstName" + '\'' +
                ", lastName='" + "testLastName" + '\'' +
                ", type=" + testType +
                ", email='" + "testEmail@example.com" + '\'' +
                ", accountAddress='" + "testAccountAddress" + '\'' +
                ", ageGroup=" + testAgeGroup +
                ", storeLocation=" + testStoreLocation +
                ", lastSeen=" + testLastSeen +
                ", basketId=" + testBasket +
                '}', customer.toString());
    }
    

    @Test
    @DisplayName("Test Store model creation and basic operations")
    public void testStoreModel() throws StoreException {
        Store store = new Store("1", "initialAddress", "initialDescription");

        //Creating Dummies
        Customer dummyCustomer = new Customer(null, null, null,
             null, null, null);
        AisleLocation dummyAisleLocation = AisleLocation.floor;
        Basket dummyBasket = new Basket(null);
        Sensor dummyDevice = new Sensor(null, null, null, null);
        Inventory dummyInventory = new Inventory(null, null, 0, 0, null, null);

        assertEquals("1", store.getId(), "ID should match");
        assertEquals("initialAddress", store.getAddress(), "Address should match");
        assertEquals("initialDescription", store.getDescription(), "Description should match");

        //Testing Setters
        store.setId("2");
        store.setAddress("testAddress");
        store.setDescription("testDescription");
        store.addCustomer(dummyCustomer);
        store.addAisle("testAisleNumber", "testAisleName", "testAisleDescription", dummyAisleLocation);
        store.addBasket(dummyBasket);
        store.addDevice(dummyDevice);
        store.addInventory(dummyInventory);

        //Testing Getters
        assertEquals("2", store.getId(), "ID should match");
        assertEquals("testAddress", store.getAddress(), "Address should match");
        assertEquals("testDescription", store.getDescription(), "Description should match");
    }

    @Test
    @DisplayName("Test Basket model operations")
    public void testBasketModel() {

    }

    @Test
    @DisplayName("Test StoreLocation model")
    public void testStoreLocationModel() {

    }

    @Test
    @DisplayName("Test Temperature enum")
    public void testTemperatureEnum() {

    }

    @Test
    @DisplayName("Test CustomerType enum")
    public void testCustomerTypeEnum() {

    }

    @Test
    @DisplayName("Test Store Exception")
    public void testStoreException() {

    }
}
