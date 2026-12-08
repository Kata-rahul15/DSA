SELECT name
FROM SalesPerson
WHERE sales_id NOT IN (
    SELECT o.sales_id
    FROM Orders o
    join company c 
    on c.com_id = o.com_id
    WHERE c.name = 'RED'
);