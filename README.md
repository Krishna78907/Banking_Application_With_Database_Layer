# Secure Banking Application (Multi-Phase Enterprise Architecture)

This repository showcases a secure and scalable Banking Backend Application, developed across two evolutionary phases. It demonstrates a clear transition from a **Plain Java (Core Logic)** architecture to an **Enterprise Persistence Layer** utilizing Hibernate ORM and MySQL.


Architecture & Project Evolution

The project is structured into two clean, isolated directories inside a single repository to reflect real-world software re-engineering and dependency separation:

secure-banking-application/
│
├── core logic/             # Phase 1: Core OOP Logic & Validation Engine
│   ├── App.java            # Main application driver and execution workflow
│   └── banku.java          # Encapsulated state management, access controls, and validation rules
│
└── Database layer/         # Phase 2: Object-Relational Mapping (ORM) Integration
    ├── hibernate.cfg.xml   # Database connection pool and dialect configuration
    └── pom.xml             # Maven dependencies management (Hibernate core, MySQL Connector)

Phase 1: Secure Core Logic
In this initial stage, the focus was entirely on building a robust business domain model without relying on external frameworks.

Encapsulation & Security: Strong input validation, data hiding, and strict state controls within banku.java to prevent unauthorized balance manipulation.

Pure Object-Oriented Design: Implementation of standard Java OOP principles to handle account operations (Deposit, Withdrawal, Balance checking) reliably via console logic.

Phase 2: Hibernate ORM & MySQL Integration
In the second phase, the application was upgraded to handle enterprise-level data persistence, moving away from volatile memory.

Object-Relational Mapping (ORM): Used Hibernate 6 to seamlessly map Java business objects to persistent relational database tables, completely reducing boilerplate JDBC code.

Database Layer: Configured a persistent MySQL database storage to ensure data persistence, integrity, and ACID compliance for transaction execution.

Configuration Management: Centralized settings via hibernate.cfg.xml managing:

Connection Pooling (Driver, URL, Username, Password).

SQL Dialect optimization for MySQL.

Schema generation and updates automatically (hbm2ddl.auto).

Tech Stack Used
Language: Java (JDK SE25)

Framework: Hibernate ORM Core

Database: MySQL Server

Dependency Management: Apache Maven

Version Control: Git & GitHub

How to Run the Project
Prerequisites
Java Development Kit (JDK 17 or higher) installed.

MySQL Server instance running.

Maven configured in your IDE (Eclipse / IntelliJ)
