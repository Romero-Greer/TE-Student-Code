package com.techelevator.ssgeek.dao;

import com.techelevator.ssgeek.model.Customer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

//import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class JdbcCustomerDaoTest extends BaseDaoTest {
    private final Customer TEST_1 = new Customer(1, "Customer 1", "Addr 1-1", "Addr 1-2", "City 1", "S1", "11111");
    private final Customer TEST_2 = new Customer(2, "Customer 2", "Addr 2-1", "Addr 2-2", "City 2", "S2", "22222");
    private final Customer TEST_3 = new Customer(3, "Customer 3", "Addr 3-1", null, "City 3", "S3", "33333");
    private final Customer TEST_4 = new Customer(4, "Customer 4", "Addr 4-1", null, "City 4", "S4", "44444");
    private JdbcCustomerDao dao;

    @BeforeEach
    public void setup() {
        dao = new JdbcCustomerDao(dataSource);
    }
    @Test
    public void getCustomerById_returns_correct_customer() {
        //Customer customer1 = mapValueToCustomer(1, "Customer 1", "Addr 1-1", "Addr 1-2", "City 1", "S1", "11111");
        //Customer customer1 = dao.getCustomerById(1);
        Customer customer = dao.getCustomerById(1);

        assertNotNull(customer, "getCustomerId(?) returned null");
        assertCustomersMatch(customer, TEST_1, "getCustomerId(?) returns wrong or partial data");
    }

    @Test
    public void getCustomers_returns_correct_list_of_all_customers() {
        List<Customer> customerList = dao.getCustomers();

        assertNotNull(customerList, "customerList should not be null");

        assertEquals(4, customerList.size());

        assertCustomersMatch(TEST_1, customerList.get(0), "List does not match");
        assertCustomersMatch(TEST_2, customerList.get(1), "List does not match");
        assertCustomersMatch(TEST_3, customerList.get(2), "List does not match");
        assertCustomersMatch(TEST_4, customerList.get(3), "List does not match");
    }

    @Test void createCustomer_successfully_creates_customer(){
        Customer createdCustomer = dao.createCustomer(mapValueToCustomer(5, "Customer 5", "Addr 5-1", null, "City 5", "S5", "55555"));
        assertNotNull(createdCustomer, "createdCustomer did not create new customer");

        int newId = createdCustomer.getCustomerId();
        assertTrue(newId > 0);

        Customer retrievedCustomer = dao.getCustomerById(newId);
        assertCustomersMatch(retrievedCustomer, createdCustomer, "Customer was not created correctly");
    }

    @Test
    public void updateCustomer_successfully_updates_customer() {
        Customer updatedCustomer = dao.getCustomerById(1);
        updatedCustomer.setName("Cust 1");
        updatedCustomer.setStreetAddress1("Addy 1-1");
        updatedCustomer.setStreetAddress2(null);
        updatedCustomer.setCity("Ytic 1");
        updatedCustomer.setState("1S");
        updatedCustomer.setZipCode("00000");

        Customer customerUpdated = dao.updateCustomer(updatedCustomer);
        assertNotNull(updatedCustomer, "updatedCustomer should not be null");

        Customer retrievedCustomer = dao.getCustomerById(1);
        assertCustomersMatch(retrievedCustomer, updatedCustomer, "Customer was not updated successfully");
    }
    private static Customer mapValueToCustomer(int customerId, String name, String streetAddress1, String streetAddress2, String city, String state, String zipCode) {
        Customer customer = new Customer();
        customer.setCustomerId(customerId);
        customer.setName(name);
        customer.setStreetAddress1(streetAddress1);
        customer.setStreetAddress2(streetAddress2);
        customer.setCity(city);
        customer.setState(state);
        customer.setZipCode(zipCode);

        return customer;
    }
    private void assertCustomersMatch(Customer expected, Customer actual, String message) {
        assertEquals(expected.getCustomerId(), actual.getCustomerId(), message);
        assertEquals(expected.getStreetAddress1(), actual.getStreetAddress1(), message);
        assertEquals(expected.getStreetAddress2(), actual.getStreetAddress2(), message);
        assertEquals(expected.getCity(), actual.getCity(), message);
        assertEquals(expected.getState(), actual.getState(), message);
        assertEquals(expected.getZipCode(), actual.getZipCode(), message);
    }
}
