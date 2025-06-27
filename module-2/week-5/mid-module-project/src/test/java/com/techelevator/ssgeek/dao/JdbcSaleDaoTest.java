package com.techelevator.ssgeek.dao;
import com.techelevator.ssgeek.model.Sale;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
public class JdbcSaleDaoTest extends BaseDaoTest {
    private final Sale TEST_1 = new Sale(1, 1, LocalDate.parse("2022-01-01"), null, "Customer 1");
    private final Sale TEST_2 = new Sale(2, 1, LocalDate.parse("2022-02-01"), LocalDate.parse("2022-02-02"), "Customer 1");
    private final Sale TEST_3 = new Sale(3, 2, LocalDate.parse("2022-03-01"), null, "Customer 2");
    private final Sale TEST_4 = new Sale(4, 2, LocalDate.parse("2022-01-01"), LocalDate.parse("2022-01-02"), "Customer 2");
    private JdbcSaleDao dao;
    @BeforeEach
    public void setup() {
    dao = new JdbcSaleDao(dataSource);
    }

    @Test
    public void getSaleById_returns_correct_sale(){
        Sale sale = dao.getSaleById(1);
        assertNotNull(sale, "sale should not be null");
        assertSalesMatch(TEST_1, sale, "Incorrect sale returned");
    }

    @Test
    public void getUnshippedSales_returns_correct_list(){
        List<Sale> unshippedSalesList = dao.getUnshippedSales();
        assertNotNull(unshippedSalesList, "unshippedSalesList should not be null");

        assertEquals(2, unshippedSalesList.size());
        assertSalesMatch(TEST_1, unshippedSalesList.get(0), "Incorrect item in list");
        assertSalesMatch(TEST_3, unshippedSalesList.get(1), "Incorrect item in list");
    }

    @Test
    public void getSalesByCustomerId_returns_correct_list(){
        List<Sale> saleList = dao.getSalesByCustomerId(1);
        assertNotNull(saleList,"sale should not be null");
        assertEquals(2, saleList.size());
        assertSalesMatch(TEST_1, saleList.get(0), "Incorrect item in list");
        assertSalesMatch(TEST_2, saleList.get(1), "Incorrect item in list");
    }

    @Test
    public void getSalesByProductId_returns_correct_list(){
        List<Sale> saleList = dao.getSalesByProductId(1);
        assertNotNull(saleList,"sale should not be null");
        assertEquals(3, saleList.size());
        assertSalesMatch(TEST_1, saleList.get(0), "Incorrect item in list");
        assertSalesMatch(TEST_2, saleList.get(1), "Incorrect item in list");
        assertSalesMatch(TEST_3, saleList.get(2), "Incorrect item in list");
    }

    @Test
    public void createSale_successfully_creates_new_sale(){
        Sale sale = new Sale(5, 3, LocalDate.parse("2022-01-01"), LocalDate.parse("2022-01-02"), "Customer 2");
        Sale createdSale = dao.createSale(sale);
        assertNotNull(createdSale, "createdSale should not be null");

        int newId = createdSale.getSaleId();
        assertTrue(newId > 0);

        Sale retrievedSale = dao.getSaleById(newId);
        assertSalesMatch(retrievedSale, createdSale, "Did not successfully create sale");
    }

    @Test
    public void updateSale_successfully_updates_correct_sale(){
        Sale saleUpdate = dao.getSaleById(1);
        saleUpdate.setCustomerId(3);
        saleUpdate.setShipDate(LocalDate.parse("2022-02-01"));
        saleUpdate.setShipDate(null);
        saleUpdate.setCustomerName("Customer 5");

        Sale updatedSale = dao.updateSale(saleUpdate);
        assertNotNull(updatedSale, "updatedSale should not be null");

        Sale retrievedSale = dao.getSaleById(1);
        assertSalesMatch(retrievedSale, updatedSale, "Sale was not updated successfully");
    }

    @Test
    public void deleteSaleById_successfully_deletes_correct_sale(){
        int rowsAffected = dao.deleteSaleById(4);
        assertEquals(1, rowsAffected, "Incorrect number of rows affected");

        Sale retrieveSale = dao.getSaleById(4);
        assertNull(retrieveSale);
    }
    private void assertSalesMatch(Sale expected, Sale actual, String message) {
        assertEquals(expected.getSaleId(), actual.getSaleId(), message);
        assertEquals(expected.getCustomerId(), actual.getCustomerId(), message);
        assertEquals(expected.getSaleDate(), actual.getSaleDate(), message);
        assertEquals(expected.getShipDate(), actual.getShipDate(), message);
        assertEquals(expected.getCustomerName(), actual.getCustomerName(), message);
    }
}
