package com.se300.store.model.unit;

import com.se300.store.model.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.sql.Date;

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
        
        System.out.println("[DEBUG_LOG] Product model test passed");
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
        assertEquals(testAgeGroup, customer.getAgeGroup(), "AgeGroup should match");
        assertEquals(testStoreLocation, customer.getStoreLocation(), "Store Location should match");
        assertEquals(testLastSeen, customer.getLastSeen(), "Date should match");
        assertEquals(testBasket, customer.getBasket(),"Basket should match");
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
                '}', customer.toString(), "Strings should match");
    }
    

    @Test
    @DisplayName("Test Store model creation and basic operations")
    public void testStoreModel() throws StoreException {
        Store store = new Store("1", "initialAddress", "initialDescription");

        //Creating Dummies
        Customer dummyCustomer = new Customer("testCustomerId", null, null,
             null, null, null);
        AisleLocation dummyAisleLocation = AisleLocation.floor;
        Aisle dummyAisle;
        Basket dummyBasket = new Basket(null);
        Sensor dummyDevice = new Sensor(null, null, null, null);
        Inventory dummyInventory = new Inventory(null, null, 0, 0, null, null);
        
        //Testing toString
        String expected = "Store{" +
                "id='" + "1" + '\'' +
                ", address='" + "initialAddress" + '\'' +
                ", description='" + "initialDescription" + '\'' +
                ", aislesMap=" + "{}" +
                ", deviceMap=" + "{}" +
                ", customerMap=" + "{}" +
                ", inventoryMap=" + "{}" +
                ", basketMap=" + "{}" +
                '}';
        assertEquals(expected, store.toString());

        //Testing Constructor
        assertEquals("1", store.getId(), "ID should match");
        assertEquals("initialAddress", store.getAddress(), "Address should match");
        assertEquals("initialDescription", store.getDescription(), "Description should match");

        //Testing Setters
        dummyAisle = store.addAisle("testAisleNumber","testAisleName", "testAisleDescription", dummyAisleLocation);
        store.setId("2");
        store.setAddress("testAddress");
        store.setDescription("testDescription");
        store.addCustomer(dummyCustomer);
        store.addBasket(dummyBasket);
        store.addDevice(dummyDevice);
        store.addInventory(dummyInventory);

        //Testing Getters
        assertEquals("2", store.getId(), "ID should match");
        assertEquals("testAddress", store.getAddress(), "Address should match");
        assertEquals("testDescription", store.getDescription(), "Description should match");
        assertEquals(dummyAisle, store.getAisle("testAisleNumber"), "Aisle should match");
        assertEquals(dummyCustomer, store.getCustomer("testCustomerId"),"Customer should match");

        //Exception / Error Testing
        assertThrows(StoreException.class, () -> {store.getAisle(null);});

        assertThrows(StoreException.class, () -> {store.addAisle("testAisleNumber",
         "testAisleName", "testAisleDescription", dummyAisleLocation);});
        assertThrows(StoreException.class, () -> {store.addCustomer(dummyCustomer);});
        assertThrows(StoreException.class, () -> {store.addBasket(dummyBasket);});
        assertThrows(StoreException.class, () -> {store.addDevice(dummyDevice);});
        assertThrows(StoreException.class, () -> {store.addInventory(dummyInventory);});

        //Testing Remove;
        store.getCustomer("testCustomerId").setId(null);
        store.removeCustomer(dummyCustomer);   
    }

    @Test
    @DisplayName("Test Basket model operations")
    public void testBasketModel() {
        Basket basket = new Basket(null);

        Store dummyStore = new Store("testStoreId", "testAddress", "testDescription");
        Customer dummyCustomer = new Customer("testCustomerId", "testFirstName", "testLastName",
                CustomerType.registered, "testEmail@example.com", "testAccountAddress");
        StoreLocation storeLocation = new StoreLocation("testStoreId", "testAisleNumber");
        StoreLocation storeLocationAway = new StoreLocation("testStoreId", "2");
        AisleLocation dummyLocation = AisleLocation.floor;

        dummyCustomer.setStoreLocation(storeLocation);

        Aisle dummyAisle = assertDoesNotThrow(() -> dummyStore.addAisle("testAisleNumber", "testAisleName", "testAisleDescription", dummyLocation));
        Aisle dummyAisle2 = assertDoesNotThrow(() -> dummyStore.addAisle("testAisleNumber2", "testAisleName2", "testAisleDescription2", dummyLocation));
        Shelf dummyShelf = assertDoesNotThrow(() -> dummyAisle.addShelf("testShelfId", "testShelfName", ShelfLevel.medium, 
                "testShelfDescription", Temperature.ambient));
        assertDoesNotThrow(() -> 
        dummyShelf.addInventory("testInventoryId", "testStoreId", "testAisleNumber", 
                "testShelfId", 100, 10, "testID", InventoryType.standard));
        
        // Set the store location on the customer
        dummyCustomer.setStoreLocation(storeLocation);

        //Testing toString
        String expected = "Basket{" +
                "id='" + "null" + '\'' +
                ", productMap=" + "{}" +
                '}';
        assertEquals(expected, basket.toString());

        //Setters
        basket.setId("1");
        basket.setCustomer(dummyCustomer);
        basket.setStore(dummyStore);

        //Getters
        assertEquals("1", basket.getId(),"Id should match");
        assertEquals(dummyCustomer, basket.getCustomer(), "Customer should match");
        assertEquals(dummyStore, basket.getStore(), "Store should match");
        
        //Add Product Testing
        dummyCustomer.setStoreLocation(storeLocationAway);
        assertThrows(StoreException.class, () -> {basket.addProduct("testID", 1);});
        dummyCustomer.setStoreLocation(storeLocation);
        
        assertDoesNotThrow(() -> {basket.addProduct("testID", 2);});
        dummyCustomer.setType(CustomerType.guest);
        assertThrows(StoreException.class, () -> {basket.addProduct("testID", 1);});
        dummyCustomer.setType(CustomerType.registered);
        assertThrows(StoreException.class, () -> {basket.addProduct("testID", 1000);});
        assertThrows(StoreException.class, () -> {basket.addProduct("testID2", 1);});

        //Remove Product
        assertThrows(StoreException.class, () -> {basket.removeProduct("testID", 100);});
        dummyCustomer.setStoreLocation(storeLocationAway);
        assertThrows(StoreException.class, () -> {basket.removeProduct("testID", 1);});
        dummyCustomer.setStoreLocation(storeLocation);

        assertDoesNotThrow(() -> {basket.removeProduct("testID", 1);});
        assertDoesNotThrow(() -> {basket.removeProduct("testID", 1);});

        assertThrows(StoreException.class, () -> {basket.removeProduct("testID3", 1);});

        //Clear Basket
        assertDoesNotThrow(() -> {basket.addProduct("testID", 2);});
        assertDoesNotThrow(() -> basket.clearBasket());
    }

    @Test
    @DisplayName("Test StoreLocation model")
    public void testStoreLocationModel() {
        StoreLocation location = new StoreLocation(null, null);
        location.setStoreId("1");
        location.setAisleId("2");

        assertEquals("1", location.getStoreId(), "Store Id should match");
        assertEquals("2", location.getAisleId(), "Aisle Id should match");

        String expected = "StoreLocation{" +
                "storeId='" + "1" + '\'' +
                ", aisleId='" + "2" + '\'' +
                '}';
        assertEquals(expected, location.toString());
    }

    @Test
    @DisplayName("Test Temperature enum")
    public void testTemperatureEnum() {
        Temperature frozen = Temperature.frozen;
        Temperature ambient = Temperature.ambient;
        Temperature refrigerated = Temperature.refrigerated;
        Temperature warm = Temperature.warm;
        Temperature hot = Temperature.hot;

        assertEquals(frozen, Temperature.frozen);
        assertEquals(ambient, Temperature.ambient);
        assertEquals(refrigerated, Temperature.refrigerated);
        assertEquals(warm, Temperature.warm);
        assertEquals(hot, Temperature.hot);
    }

    @Test
    @DisplayName("Test CustomerType enum")
    public void testCustomerTypeEnum() {
        CustomerType guest = CustomerType.guest;
        CustomerType registered = CustomerType.registered;

        assertEquals(guest, CustomerType.guest);
        assertEquals(registered, CustomerType.registered);
    }  

    @Test
    @DisplayName("Test Store Exception")
    public void testStoreException() {
        StoreException storeException = new StoreException(null, null);

        storeException.setAction("testAction");
        storeException.setReason("testReason");

        assertEquals("testAction", storeException.getAction());
        assertEquals("testReason", storeException.getReason());
    }
}
