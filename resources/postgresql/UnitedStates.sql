SELECT state_name, population, sales_tax
FROM state
WHERE sales_tax >= 7
	OR population < 1000000
ORDER BY state_name ASC;

SELECT state_name, population, area, population/area AS population_density
FROM state
ORDER BY population_density ASC;

SELECT state_name, population, area, population/area AS population_density
FROM state
WHERE population/area > 100
ORDER BY population_density DESC;

SELECT state_name, state_nickname
FROM state
ORDER BY area DESC
LIMIT 1;