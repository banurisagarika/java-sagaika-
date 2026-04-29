/*
write a Query to Get Total Sales for Each Product

Refer the hint for table structure.

Sample output
-------------
Name          TotalSales                                                                                                      
Laptop           2400.00                                                                                                         
Keyboard         375.00                                                                                                  
Smartphone       1600.00                                                                                                 
Mouse            320.00                                                                                                          
 
*/

use fs;
-- write your query below

--query 6
/*
write a Query to Get Products Ordered More Than 3 Times

Refer the hint for table structure.

Sample output
-------------
Name        TimesOrdered                                                                                                    
Keyboard        4                                                                                                       
Mouse           6                                                                                                               

*/

use fs;
-- write your query below

--query 7

/*

write a Query to Get All Cancelled Orders with Product Details
 
Refer the hint for table structure.

Sample output
-------------
OrderID Name       Quantity        UnitPrice                                                                               
1004    Mouse        1               40.00                                                                                           
1007    Smartwatch   1               250.00                                                                                  
                                                                                         

*/

use fs;
-- write your query below

--query 8

/*
write a Query Using a Correlated Subquery to Get the Latest Order for Each Customer

Refer the hint for table structure.

Sample output
-------------
OrderID   CustomerID      OrderDate       TotalCost                                                                       
1006        5            2024-10-12        550.00                                                                                  
1007        6            2024-10-14        250.00                                                                                  
1008        7            2024-10-15        1200.00                                                                                 


*/

use fs;
-- write your query below

--query 9

/*
write a Query to Get Monthly Sales Summary

Refer the hint for table structure.

Sample output
-------------
Month      MonthlySales                                                                                                    
2024-10    6475.00

*/

use fs;
-- write your query below


--query 10

/*
write a Query to List Customers Who Never Placed an Order

Refer the hint for table structure.

Sample output
-------------
CustomerID      Name                                                                                                    
8              Henry Taylor                                                                                                    
9              Irene Green 

*/

use fs;
-- write your query below

-- query 11

/*
Write a query to find orders placed in the last 20 days.


Refer the hint for table structure.

Sample output
-------------
OrderID  CustomerID      OrderDate       TotalCost                                                                       
1001     1               2024-10-10      1250.00                                                                                 
1002     2               2024-10-12      850.00                                                                                  
  

*/

use fs;
-- write your query below


-- query 12

/*
Write a Query to Extract the month and year from the order date


Refer the hint for table structure.

Sample output
-------------
OrderID  CustomerID      OrderMonth     OrderYear                                                                       
1001     1               10             2024                                                                                            
1002     2               10             2024                                                                                            
1003     1               10             2024                                                                                            
1004     3               10             2024                                                                                            


*/

use fs;
-- write your query belo

-- query 13

/*
Write a Query to get the top 5 customers with the highest total sales.


Refer the hint for table structure.

/*
Write a query to calculate the number of days since each order was placed


Refer the hint for table structure.

Sample output
-------------
OrderID   CustomerID   OrderDate       DaysSinceOrder                                                                  
1001      1            2024-10-10      20                                                                                      
1002      2            2024-10-12      18                                                                                      
1003      1            2024-10-15      15                                                                                      
1004      3            2024-10-14      16                                                                                      
1005      4            2024-10-13      17                                                                                      


*/

use fs;
-- write your query below


--query 14


/*
Write a query to find orders placed in October 2024.

Refer the hint for table structure.

Sample output
-------------
OrderID  CustomerID   OrderDate                                                                                       
1001     1            2024-10-10                                                                                              
1002     2            2024-10-12                                                                                              
1003     1            2024-10-15                                                                                              
1004     3            2024-10-14                                                                                              
1005     4            2024-10-13                                                                                              

*/

use fs;
-- write your query below


-- query 15

/*
Write a query to find customers who have placed orders in the last 30 days.
/*
Write a query to find orders that were placed on weekends

Refer the hint for table structure.

Sample output
-------------
OrderID  CustomerID   OrderDate                                                                                       
1002     2            2024-10-12                                                                                              
1005     4            2024-10-13                                                                                              
                                                                                              
*/

use fs;
-- write your query below


