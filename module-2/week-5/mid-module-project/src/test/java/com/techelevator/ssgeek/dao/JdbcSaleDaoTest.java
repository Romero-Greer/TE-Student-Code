package com.techelevator.ssgeek.dao;
import com.techelevator.ssgeek.model.Sale;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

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
    public void getSaleById_returns_correct_sale(){}

    @Test
    public void getUnshippedSales_returns_correct_list(){}

    @Test
    public void getSalesByCustomerId_returns_correct_list(){}

    @Test
    public void getSalesByProductId_returns_correct_list(){}

    @Test
    public void createSale_successfully_creates_new_sale(){}

    @Test
    public void updateSale_successfully_updates_correct_sale(){}

    @Test
    public void deleteSaleById_successfully_deletes_correct_sale(){}
    private void assertProductsMatch(Sale expected, Sale actual, String message) {
        assertEquals(expected.getSaleId(), actual.getSaleId(), message);
        assertEquals(expected.getCustomerId(), actual.getCustomerId(), message);
        assertEquals(expected.getSaleDate(), actual.getSaleDate(), message);
        assertEquals(expected.getShipDate(), actual.getShipDate(), message);
        assertEquals(expected.getCustomerName(), actual.getCustomerName(), message);
    }
}
