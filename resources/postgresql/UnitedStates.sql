SELECT city_name, population
FROM city
WHERE state_abbreviation = 'OH'
ORDER BY city_name;

SELECT city_name, area
From city
WHERE state_abbreviation = 'PA'
Order By city_name DESC;

SELECT state_name, population, sales_tax
FROM state
Where census_region = 'West'
ORDER BY sales_tax;

SELECT state_name, population, state_nickname
From state
Where census_region = 'Northeast'
ORDER BY population DESC;

SELECT city_name, state_abbreviation, population
FROM city
ORDER BY population DESC
LIMIT 5;

SELECT state_name, state_abbreviation, population, area
FROM state
WHERE area > 200000
ORDER BY area DESC;

SELECT park_name, date_established, area
FROM park
ORDER BY area ASC
LIMIT 10;

SELECT city_name, population
FROM city
WHERE state_abbreviation = 'CA'
AND population < 150000
ORDER BY population ASC;

SELECT state_name, state_abbreviation, population, sales_tax
FROM state
WHERE sales_tax > 6.6
ORDER BY sales_tax ASC, state_name ASC;

SELECT park_name, area
FROM park
WHERE area <= 700
ORDER BY area DESC;

SELECT city_name, state_abbreviation, population
FROM city
WHERE state_abbreviation = 'CO'
	OR state_abbreviation = 'AZ'
ORDER BY state_abbreviation ASC, population DESC;

SELECT state_name, state_nickname, sales_tax
FROM state
WHERE census_region = 'West'
	AND sales_tax > 0
	OR census_region = 'South'
	AND sales_tax > 0
ORDER BY sales_tax DESC, state_name ASC;

SELECT state_name, state_abbreviation, population
FROM state
WHERE state_nickname IS NULL
ORDER BY state_name ASC;

SELECT state_name, state_nickname, census_region
FROM state
WHERE state_name LIKE 'New%'
ORDER BY census_region ASC, state_nickname ASC;

SELECT city_name, state_abbreviation, population
FROM city
WHERE city_name LIKE '%City'
ORDER BY population DESC;

SELECT park_name, date_established, area
FROM park
WHERE park_name LIKE '%Canyon%'
ORDER BY date_established ASC;

SELECT state_name, population, area
FROM state
WHERE census_region IS NULL
	AND area < 5000
Order BY area DESC;