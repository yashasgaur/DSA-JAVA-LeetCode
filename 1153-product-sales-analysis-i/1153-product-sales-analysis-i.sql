SELECT product_name, year, price 
FROM Sales AS a
INNER JOIN Product AS b
WHERE a.product_id = b.product_id;