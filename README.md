# Lab: JPA Relationships & Filtering
> **A Spring Boot practical exercise on mapping Department-Employee relationships.**

## 📖 Overview
This project is a hands-on laboratory designed to demonstrate the implementation of **One-to-Many** and **Many-to-One** database relationships using **Spring Data JPA**. It provides a robust RESTful API that handles the lifecycle of Departments and Employees, featuring advanced search filters and dynamic query capabilities.



## 🎯 Learning Objectives
* **Relationship Mapping:** Understand the owner side of relationships and how to map `@OneToMany` and `@ManyToOne` correctly.
* **Data Consistency:** Ensure bidirectional coherence between `Department` and `Employee` entities.
* **Dynamic Querying:** Develop custom filtering logic using Spring Data JPA's Query Methods.
* **Layered Architecture:** Practice clean code principles by separating Domain, Application (Service), and Presentation (Controller/DTO) layers.

## 🛠️ Functional Requirements

### CRUD Operations
* **Departments:** Register and find by ID.
* **Employees:** Register (linking to an existing department), find by ID, and list all.

### Advanced Filtering
Implement the following search capabilities:
1.  **Filter by Department:** Retrieve all employees for a specific `departamentoId`.
2.  **Filter by Name:** Retrieve employees using partial name matching (case-insensitive).
3.  **Identity Filter (Combined):** Retrieve a record that matches both the Employee `id` **AND** `name`.

## ⚠️ Key Challenges
* **Foreign Key (FK) Management:** Identifying that the `Employee` entity must hold the reference to the `Department`.
* **Recursion Handling:** Avoiding infinite JSON loops when serializing bidirectional relationships by using DTOs.
* **Validation:** Ensuring data integrity with `Jakarta Validation` (`@Valid`).



## 📂 Architecture
* `domain.entity`: JPA Entities (`Departamento`, `Funcionario`).
* `infrastructure.repository`: Data access interfaces.
* `application.service`: Business logic and mapping.
* `presentation.controller`: REST endpoints.
* `presentation.dto`: Input and output data transfer objects.

## 🏆 Bonus Challenge
Implement a specific endpoint to return a `Departamento` with its full list of associated `Funcionario` entities, properly wrapped in a Response DTO.

---
*Developed for educational purposes in the context of Java/Spring Boot development.*