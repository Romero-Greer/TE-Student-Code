SELECT city_name || ', ' || state_abbreviation AS name_and_state, population
	FROM city
	WHERE state_abbreviation IN ('IN', 'WV', 'MI', 'PA', 'KY')
	ORDER BY state_abbreviation ASC, city_name;
	
SELECT state_name || ' (' || state_nickname || ')'
	FROM state
	WHERE state_nickname IS NOT NULL
	ORDER BY state_nickname ASC;
	
SELECT city_name, population, area, population/area AS population_density
FROM city
WHERE population/area > 5000
ORDER BY population_density DESC;

SELECT ROUND(AVG(population),2) AS average_population
FROM state
WHERE census_region = 'West';

SELECT SUM(population) AS california_population
FROM city
WHERE state_abbreviation = 'CA';

SELECT SUM(population) AS south_population
FROM state
WHERE census_region = 'South';

SELECT population AS largest_state_population
FROM state
ORDER BY population DESC
LIMIT 1;

SELECT area AS smallest_northeast_area
FROM state
WHERE census_region = 'Northeast'
ORDER BY area ASC
LIMIT 1;

SELECT population  AS largest_city_population
FROM city
ORDER BY population DESC
LIMIT 1;

SELECT population AS smallest_oregon_population
FROM city
WHERE state_abbreviation = 'OR'
ORDER BY population ASC
LIMIT 1;

SELECT ROUND(AVG(sales_tax), 2) AS average_sales_tax
FROM state;

SELECT ROUND(AVG(population), 2) AS average_washington_population
FROM city
WHERE state_abbreviation = 'WA';

SELECT city_name, state_abbreviation, population
FROM city
WHERE state_abbreviation IN 
		(SELECT state_abbreviation
		From state
		WHERE census_region IN ('Midwest', 'Northeast'))
ORDER BY state_abbreviation, population DESC;
		
SELECT city_name, state_abbreviation
FROM city
WHERE state_abbreviation IN (
		SELECT state_abbreviation
		FROM park_state)
ORDER BY state_abbreviation, city_name;

SELECT park_name, date_established, area
FROM park
WHERE park_id IN (
		SELECT park_id
		FROM park_state
		WHERE state_abbreviation IN ('WY', 'MT'))
ORDER BY park_name;

SELECT AVG(area) AS average_park_area
FROM PARK
WHERE has_camping = TRUE;

SELECT population/area AS population_density
FROM state
ORDER BY population_density DESC
LIMIT 1;

SELECT COUNT(*) AS num_cities, state_abbreviation
FROM city
WHERE state_abbreviation != 'DC'
GROUP BY state_abbreviation
ORDER BY state_abbreviation;

