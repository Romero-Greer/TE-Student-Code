-- database m2_final_project
BEGIN TRANSACTION;

-- *************************************************************************************************
-- Drop all db objects in the proper order
-- *************************************************************************************************

DROP TABLE IF EXISTS cart_products;
DROP TABLE IF EXISTS cart;
DROP TABLE IF EXISTS products;
DROP TABLE IF EXISTS users;

-- *************************************************************************************************
-- Create the tables and constraints
-- *************************************************************************************************

--users (name is pluralized because 'user' is a SQL keyword)
CREATE TABLE users (
	user_id SERIAL,
	username varchar(50) NOT NULL UNIQUE,
	password_hash varchar(200) NOT NULL,
	role varchar(50) NOT NULL,
	name varchar(50) NOT NULL,
	address varchar (100) NOT NULL,
	city varchar (50) NOT NULL,
	state_code varchar(2) NOT NULL,
	zip varchar (15) NOT NULL,
	CONSTRAINT PK_user PRIMARY KEY (user_id)
);

CREATE TABLE products (
product_id SERIAL,
product_sku varchar(50) NOT NULL UNIQUE,
name varchar(50) NOT NULL,
description varchar(100),
price numeric(10,2) NOT NULL,
image_name varchar(50) NOT NULL,
CONSTRAINT PK_product PRIMARY KEY (product_id)
);

CREATE TABLE cart (
cart_id SERIAL,
user_id int UNIQUE,
CONSTRAINT PK_cart_id PRIMARY KEY(cart_id),
CONSTRAINT FK_cart_users FOREIGN KEY(user_id) REFERENCES users(user_id)
);

CREATE TABLE cart_products (
cart_id int NOT NULL,
product_id int NOT NULL,
quantity int,
CONSTRAINT PK_cart_products PRIMARY KEY(cart_id, product_id),
CONSTRAINT FK_cart FOREIGN KEY(cart_id) REFERENCES cart(cart_id),
CONSTRAINT FK_products FOREIGN KEY(product_id) REFERENCES products(product_id)
);

-- *************************************************************************************************
-- Insert some sample starting data
-- *************************************************************************************************

-- Users
-- Password for all users is password
INSERT INTO
    users (username, password_hash, role, name, address, city, state_code, zip)
VALUES
    ('user', '$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem','ROLE_USER', 'User', '123 User St', 'Usercity', 'SC', '54321'),
    ('admin','$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem','ROLE_ADMIN', 'Admin', '123 Admin St', 'Admincity', 'SC', '12345');

 INSERT INTO
    products (product_sku, name, description, price, image_name)
 VALUES
    ('MUG-023', 'Solar Geeks coffee mug', 'Start your day off right!', 14.99, 'Product-MUG-023.jpg'),
    ('YET-001', 'Solar Geeks Yeti', 'Keep cool all day long.', 21.99, 'Product-YET-001.jpg'),
    ('ART-256', 'Galactic poster', 'Beautiful view of a galaxy', 9.59, 'Product-ART-256.jpg'),
    ('TOY-978', 'Toy rocket', 'To infinite imagination', 39.99, 'Product-TOY-978.jpg'),
    ('EAT-235',	'Astronaut ice cream', 'As cold as space', 5.79, 'Product-EAT-215.jpg'),
    ('HAT-928',	'Solar Geeks baseball cap',	'Look stylish with our logo', 16.89, 'Product-HAT-908.jpg'),
    ('LIT-612',	'Intro to Astrophysics', 'Learn about astrophysics', 7.99, 'Product-LIT-612.jpg');


COMMIT TRANSACTION;
