# i2i Academy - Apache Ignite 3 Telecommunication Subscriber Simulation

This repository contains a modular Java client application developed as part of the i2i Academy curriculum. The project demonstrates the integration and operations of an In-Memory Data Grid (IMDG) using the modern Apache Ignite 3 Thin Client architecture.

## Project Scope & Objectives
* **Infrastructure Setup:** Deploying a single-node Apache Ignite 3 cluster using Docker.
* **Database Operations:** Dynamically initializing schema, creating the `Subscriber` table, and ensuring a fresh start via runtime `TRUNCATE` tasks.
* **Data Simulation:** Inserting baseline profiles and simulating dynamic telecommunication service consumption changes (Data, SMS, Call voice records) followed by transactional updates back to the memory cluster.

## Technology Stack
* **Language:** Java 17/21
* **Database Technology:** Apache Ignite 3.0.0 (In-Memory Data Grid)
* **Environment:** Docker
