-- 11. The average sales tax of all states, territories, and districts. Name the column 'average_sales_tax'.
-- Expected answer is around 4.9%
-- (1 row)
SELECT ROUND(AVG(sales_tax), 2) AS average_sales_tax
FROM state;
