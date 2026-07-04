# SapCloudStorageManager

A Spring Boot utility that manages cloud object storage assets by mirroring metadata securely to a local PostgreSQL instance and streaming file assets to an AWS S3 architecture sandbox.

## 🛠️ Infrastructure Architecture & Ports
This project connects to containerized dependencies managed inside Docker Desktop.

| Service | Local Host Port | Target Container Port | Purpose |
| :--- | :--- | :--- | :--- |
| **PostgreSQL** | `8103` | `5432` | Stores invoice asset metadata and transaction audit trails. |
| **LocalStack** | `8104` | `4566` | Simulates an offline AWS S3 cloud vault infrastructure. |

## 🚀 How to Run Locally

### 1. Start Docker Infrastructure
Launch Docker Desktop and ensure your containers are configured with the following images and open host ports:
* **Database**: `postgres:latest` mapped to host port `8103`
* **AWS Sandbox**: `localstack/localstack:3.4.0` mapped to host port `8104`

### 2. Execution Trace
Run the main `SapCloudStorageManager` class in IntelliJ. A successful run initializes the infrastructure, streams a test invoice payload, and confirms with an exit code 0:
* **Target S3 Bucket Created**: `sap-invoice-vault`
* **Secure Cloud Path**: `invoices/INV-2026-XYZ.txt`
* **Test Client Asset Processed**: Matharsa Corp ($185,200.00 USD)
