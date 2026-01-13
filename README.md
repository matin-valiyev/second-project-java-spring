📌 Project Description

This project is a Spring Boot–based RESTful backend application created to illustrate essential CRUD (Create, Read, Update, Delete) operations for a Product entity. The primary aim of this project is to help understand:

REST API fundamentals

Layered architecture in Spring Boot

DTO usage for request and response handling

Exception handling mechanisms

API documentation and testing through Swagger UI

This project is appropriate for academic purposes, backend development practice, and learning Spring Boot fundamentals.

🎯 Project Objectives

Implement RESTful endpoints according to best practices

Apply separation of concerns using controller, service, repository, and domain layers

Use DTOs for managing API requests and responses

Provide interactive API documentation with Swagger

Demonstrate a clean and maintainable backend design

🧱 Technology Stack

Java 17+

Spring Boot

Spring Web

Spring Data JPA

Maven

Swagger / OpenAPI


Features – API Endpoints
Create – POST "/"
Enables clients to create a new product by sending product data in the request body. The createProduct method processes the request and returns the created product.

<img width="1169" height="237" alt="Screenshot 2026-01-13 124729" src="https://github.com/user-attachments/assets/1394d3f1-5f4e-4b5c-b076-9b28219905b3" />

Get – GET "/{id}"
Returns the product that corresponds to the given ID. If the product is not found, a ProductNotFound exception is thrown.

<img width="1168" height="720" alt="Screenshot 2026-01-13 124757" src="https://github.com/user-attachments/assets/9cd13b60-b8c4-42c9-b5ea-6ca412841021" />

Update – PUT "/{id}"
Allows modification of an existing product by providing updated product information in the request body. The product is identified using its ID.

<img width="998" height="907" alt="Screenshot 2026-01-13 124853" src="https://github.com/user-attachments/assets/f03993e2-5d52-4c50-8d9e-f77d3b9697de" />
<img width="969" height="333" alt="Screenshot 2026-01-13 124931" src="https://github.com/user-attachments/assets/025ad390-18cd-4763-b0ab-66052eecfd3e" />

Get – GET "/"
Retrieves a list of all products available in the system.

<img width="969" height="333" alt="Screenshot 2026-01-13 124931" src="https://github.com/user-attachments/assets/f7dd4774-42e1-4b00-98d1-5e51e2e16865" />

Delete – DELETE "/{id}"
Removes a specific product from the database using its ID.

<img width="1441" height="780" alt="Screenshot 2026-01-13 125049" src="https://github.com/user-attachments/assets/6af61093-c479-4ae5-9357-324e15d1021c" />
<img width="1453" height="894" alt="Screenshot 2026-01-13 125121" src="https://github.com/user-attachments/assets/1d2f3d34-c288-449d-b650-f32f2e6c7b06" />

X Exception Handling
A ProductNotFoundException is thrown whenever the provided product ID does not match any existing product.

<img width="1426" height="881" alt="Screenshot 2026-01-13 125135" src="https://github.com/user-attachments/assets/a670b6bf-d161-4e82-9904-6ba5e5501e30" />


Example JSON Request Bodies

Create - POST

{

"name" : "Example Product Name"

}

<img width="1422" height="266" alt="Screenshot 2026-01-13 125246" src="https://github.com/user-attachments/assets/a0a96f6f-57d3-4e59-b666-455b5906feba" />

Update - PUT

{

"name" : "New Product Name",

"id" : productID

}

<img width="998" height="907" alt="Screenshot 2026-01-13 124853" src="https://github.com/user-attachments/assets/31189ea4-f32d-4769-acf6-ba7cfd4f1308" />
<img width="969" height="333" alt="Screenshot 2026-01-13 124931" src="https://github.com/user-attachments/assets/e6703c10-f5b0-4f96-8edd-3fb9500ccfaf" />




















Swagger / OpenAPI
