package com.techelevator.ssgeek.dao;

import com.techelevator.ssgeek.model.LineItem;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import javax.sound.sampled.Line;
import java.math.BigDecimal;
import java.util.List;

public class JdbcLineItemDaoTest extends BaseDaoTest{
    private final LineItem TEST_1 = new LineItem(1,1,1,1,"Product 1", new BigDecimal("9.99"));
    private final LineItem TEST_2 = new LineItem(2,1,2,1,"Product 2", new BigDecimal("19.00"));
    private final LineItem TEST_3 = new LineItem(3,1,4,1,"Product 4", new BigDecimal("0.99"));
    private final LineItem TEST_4 = new LineItem(4,2,4,10,"Product 4", new BigDecimal("0.99"));
    private final LineItem TEST_5 = new LineItem(5,2,1,10,"Product 1", new BigDecimal("9.99"));
    private final LineItem TEST_6 = new LineItem(6,3,1,100,"Product 1", new BigDecimal("9.99"));
    private JdbcLineItemDao dao;
    @BeforeEach
    public void setup() {
        dao = new JdbcLineItemDao(dataSource);
    }
    @Test
    public void getLineItemBySaleId_returns_correct_list(){
        List<LineItem> lineItemList = dao.getLineItemsBySaleId(1);
        assertNotNull(lineItemList, "lineItemList should not be null");
        assertEquals(3, lineItemList.size(), "Incorrect size of list");
        assertLineItemsMatch(TEST_1, lineItemList.get(0), "Incorrect item in list");
        assertLineItemsMatch(TEST_2, lineItemList.get(1), "Incorrect item in list");
        assertLineItemsMatch(TEST_3, lineItemList.get(2), "Incorrect item in list");
    }

    private void assertLineItemsMatch (LineItem expected, LineItem actual, String message) {
        assertEquals(expected.getLineItemId(), actual.getLineItemId(), message);
        assertEquals(expected.getSaleId(), actual.getSaleId(), message);
        assertEquals(expected.getProductId(), actual.getProductId(), message);
        assertEquals(expected.getQuantity(), actual.getQuantity(), message);
        assertEquals(expected.getProductName(), actual.getProductName(), message);
        assertEquals(expected.getPrice(), actual.getPrice(), message);
    }
}
