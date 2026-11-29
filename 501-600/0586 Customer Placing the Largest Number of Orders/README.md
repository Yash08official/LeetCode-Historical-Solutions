---
comments: true
difficulty: Easy
edit_url: https://github.com/Yash08official/LeetCode-Historical-Solutions/tree/main/501-600/0586 Customer Placing the Largest Number of Orders/README.md
tags:
  - Database
---

<!-- problem:start -->

# [586. Customer Placing the Largest Number of Orders](https://leetcode.com/problems/customer-placing-the-largest-number-of-orders)

[![Difficulty: Easy](https://img.shields.io/badge/Difficulty-Easy-00b8a3?style=for-the-badge)](https://leetcode.com/problems/customer-placing-the-largest-number-of-orders)
[![Language: SQL](https://img.shields.io/badge/Language-SQL-orange?style=for-the-badge)](./586customer-placing-the-largest-number-of-orders.sql)

## Description

<!-- description:start -->

Table: `Orders`


+-----------------+----------+
| Column Name     | Type     |
+-----------------+----------+
| order_number    | int      |
| customer_number | int      |
+-----------------+----------+
order_number is the primary key (column with unique values) for this table.
This table contains information about the order ID and the customer ID.


 

Write a solution to find the `customer_number` for the customer who has placed the largest number of orders.

The test cases are generated so that exactly one customer will have placed more orders than any other customer.

The result format is in the following example.

 
Example 1:


Input: 
Orders table:
+--------------+-----------------+
| order_number | customer_number |
+--------------+-----------------+
| 1            | 1               |
| 2            | 2               |
| 3            | 3               |
| 4            | 3               |
+--------------+-----------------+
Output: 
+-----------------+
| customer_number |
+-----------------+
| 3               |
+-----------------+
Explanation: 
The customer with number 3 has two orders, which is greater than either customer 1 or 2 because each of them only has one order. 
So the result is customer_number 3.


 
Follow up: What if more than one customer has the largest number of orders, can you find all the `customer_number` in this case?

<!-- description:end -->

## Solutions

### SQL

``` sql
# Write your MySQL query statement below
SELECT customer_number
FROM orders
GROUP BY customer_number
ORDER BY COUNT(1) DESC
LIMIT 1;
```

**Complexity Analysis:**

- **Time Complexity:** O(N log N) for grouping and sorting
- **Space Complexity:** O(N) for temporary group table

<!-- problem:end -->
