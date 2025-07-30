package com.techelevator;

import com.techelevator.dao.JdbcCartProductsDao;
import com.techelevator.dao.JdbcUserDao;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
    /*public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("org.postgresql.Driver");
        dataSource.setUrl("jdbc:postgresql://localhost:5432/m2_final_project");
        dataSource.setUsername("postgres");
        dataSource.setPassword("postgres1");

        JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
        //JdbcUserDao dao = new JdbcUserDao(jdbcTemplate);

        //dao.getUsers().forEach(System.out::println);
        JdbcCartProductsDao jdbcCartProductsDao = new JdbcCartProductsDao(jdbcTemplate);

        jdbcCartProductsDao.getCartProductsByUserId(1).forEach(System.out::println);
    }*/
}
