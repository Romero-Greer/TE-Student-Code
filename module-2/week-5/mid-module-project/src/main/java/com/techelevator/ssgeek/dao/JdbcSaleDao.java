package com.techelevator.ssgeek.dao;

import com.techelevator.ssgeek.exception.DaoException;
import com.techelevator.ssgeek.model.Sale;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.BadSqlGrammarException;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

public class JdbcSaleDao implements SaleDao {
    private final JdbcTemplate jdbcTemplate;
    private final String SALE_SELECT = "SELECT sa.sale_id, sa.customer_id, sa.sale_date, sa.ship_date, customer.name AS customer_name FROM sale sa ";

    public JdbcSaleDao(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }
    @Override
    public Sale getSaleById(int saleId) {
        Sale sale = null;
        String sql = SALE_SELECT +
                "JOIN customer ON customer.customer_id = sa.customer_id " +
                "WHERE sale_id = ?";
        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, saleId);

        while (results.next()) {
            sale = mapRowToSale(results);
        }
        return sale;
    }

    @Override
    public List<Sale> getUnshippedSales() {
        List<Sale> saleList = new ArrayList<>();
        String sql = SALE_SELECT +
                "JOIN customer ON customer.customer_id = sa.customer_id " +
                "WHERE ship_date IS NULL";
        SqlRowSet results = jdbcTemplate.queryForRowSet(sql);

        while (results.next()) {
            saleList.add(mapRowToSale(results));
        }
        return saleList;
    }

    @Override
    public List<Sale> getSalesByCustomerId(int customerId) {
        List<Sale> saleList = new ArrayList<>();
        String sql = SALE_SELECT +
                "JOIN customer ON customer.customer_id = sa.customer_id " +
                "WHERE sa.customer_id = ?";
        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, customerId);

        while (results.next()) {
            saleList.add(mapRowToSale(results));
        }
        return saleList;
    }

    @Override
    public List<Sale> getSalesByProductId(int productId) {
        List<Sale> saleList = new ArrayList<>();
        String sql = "SELECT sale.sale_id, sale.customer_id, sale_date, ship_date, customer.name AS customer_name " +
                "From sale " +
                "JOIN line_item ON line_item.sale_id = sale.sale_id " +
                "JOIN customer ON customer.customer_id = sale.customer_id " +
                "WHERE line_item.product_id = ?";
        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, productId);

        while (results.next()) {
            saleList.add(mapRowToSale(results));
        }
        return saleList;
    }

    @Override
    public Sale createSale(Sale newSale) {
        Sale newestSale = null;
        String sql = "INSERT INTO sale (customer_id, sale_date, ship_date) VALUES (?, ?, ?) " +
                "RETURNING sale_id";

        try {
            Integer newSaleId = jdbcTemplate.queryForObject(sql, Integer.class, newSale.getCustomerId(), newSale.getSaleDate(), newSale.getShipDate());

            newestSale = getSaleById(newSaleId);
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database");
        } catch (BadSqlGrammarException e) {
            throw new DaoException("SQL syntax error", e);
        } catch (DataIntegrityViolationException e) {
            throw new DaoException("Data integrity violation");
        }
        return newestSale;
    }

    @Override
    public Sale updateSale(Sale updatedSale) {
        Sale saleUpdate = null;
        String sql = "UPDATE sale SET customer_id = ?, sale_date = ?, ship_date = ? " +
                "WHERE sale_id = ?";

        try {
            int rowsAffected = jdbcTemplate.update(sql, updatedSale.getCustomerId(), updatedSale.getSaleDate(), updatedSale.getShipDate(), updatedSale.getSaleId());

            if (rowsAffected == 0) {
                throw new DaoException("Zero rows affected, expected at least one");
            } else {
                saleUpdate = getSaleById(updatedSale.getSaleId());
            }
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database");
        } catch (BadSqlGrammarException e) {
            throw new DaoException("SQL syntax error");
        } catch (DataIntegrityViolationException e) {
            throw new DaoException("Data integrity violation");
        }
        return saleUpdate;
    }

    @Override
    public int deleteSaleById(int saleId) {
        int rowsAffected = 0;
        String deleteFromSaleSql = "DELETE FROM sale " +
                "WHERE sale_id = ?";
        String deleteFromLineItemSql = "DELETE FROM line_item " +
                "WHERE sale_id = ?";

        try {
            jdbcTemplate.update(deleteFromLineItemSql, saleId);

            rowsAffected = jdbcTemplate.update(deleteFromSaleSql, saleId);
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database");
        } catch (BadSqlGrammarException e) {
            throw new DaoException("SQL syntax error", e);
        } catch (DataIntegrityViolationException e) {
            throw new DaoException("Data integrity violation");
        }
        return rowsAffected;
    }
    private Sale mapRowToSale(SqlRowSet results) {
        Sale sale = new Sale();
        sale.setSaleId(results.getInt("sale_id"));
        sale.setCustomerId(results.getInt("customer_id"));
        sale.setSaleDate(results.getDate("sale_date").toLocalDate());
        if (results.getDate("ship_date") != null) {
            sale.setShipDate(results.getDate("ship_date").toLocalDate());
        }
        sale.setCustomerName(results.getString("customer_name"));
        return sale;
    }
}
