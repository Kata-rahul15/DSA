# Write your MySQL query statement belo
update salary 
set sex =
CASE 
    when sex ='m' then 'f'
    when sex ='f' then 'm'
END;