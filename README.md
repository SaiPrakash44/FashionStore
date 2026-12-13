# FashionStore

A clothing e-commerce web application built with **JSP, Servlets, JDBC and MySQL**, running on **Apache Tomcat 10**, following the **MVC** pattern.

## Features
- Browse products by category, search with live suggestions, and sort by price
- Product details with size selection
- Register, login and logout (passwords are hashed with BCrypt)
- Shopping bag: add, change quantity, remove (Add to bag works without a page reload)
- Checkout with Cash on Delivery, order confirmation, order history with status tracker
- Profile page: edit details and change password

## Tech stack
HTML, CSS, JavaScript, JSP, Java Servlets, JDBC, MySQL, Apache Tomcat 10.1, Maven

## How to run it
1. Install **Java 17 or later**, **MySQL 8** and **Apache Tomcat 10.1**.
2. In MySQL, run `database/schema.sql`, then `database/sample-data.sql`.
3. Copy `src/main/resources/db.properties.example` to `src/main/resources/db.properties` and enter your MySQL username and password.
4. Import the project into Eclipse (**File > Import > Existing Maven Projects**), add a Tomcat 10.1 server, and choose **Run As > Run on Server**.
5. Open `http://localhost:8080/FashionStore/`.

## Demo account
- Email: `rahul@example.com`
- Password: `Test@123`

## Project structure
- `model`: plain Java classes, one per table
- `dao` and `dao.impl`: all JDBC and SQL code
- `controller`: servlets
- `util`: helpers (database connection, password hashing, sessions)
- `src/main/webapp/WEB-INF/views`: JSP pages
- `src/main/webapp/assets`: CSS, JavaScript and images