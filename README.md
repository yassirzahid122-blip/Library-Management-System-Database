# Library Management System (Database Interface)

A robust backend database interface application combining a normalized **MySQL** relational database schema with an interactive **Java** console client using **JDBC (Java Database Connectivity)**. The system enables seamless, production-scale tracking of assets, patrons, and rental transaction pipelines.

## 📊 Database Architecture & Design
The system is built upon a fully normalized relational schema consisting of three primary tables: `Book`, `Member`, and `Transaction`. 

* **Data Integrity:** Relationships are strictly mapped using automated primary and foreign key constraints to prevent orphaned logs.
* **Scale Testing:** The production schema was stress-tested and populated with over 400 mock multi-variant data records generated using advanced configuration sets to replicate realistic real-world library usage patterns.

## 🚀 Key Programmatic Features
* **Parameterized Query Security:** Utilizes Java `PreparedStatement` protocols to abstract SQL logic. This implements data binding mechanics that completely mitigate risks associated with SQL Injection attacks.
* **Advanced Aggregation Queries:** Employs explicit structural table `JOIN` operations, localized chronological functions (`MONTH()`, `YEAR()`), conditional array clustering (`GROUP BY`), and post-aggregation filtering queries (`HAVING COUNT(*) > 5`) to deliver high-performance data analytics.
* **Resource Optimization Architecture:** Programmed using modern structural Java `try-with-resources` control patterns. This guarantees immediate, automatic closing of database connections and input streaming scanners to protect server computational integrity.

## 🛠️ Tech Stack & Protocols
* **Programming Core:** Java SE (Standard Edition)
* **Database Engine:** MySQL Server
* **Drivers & Libraries:** JDBC (Java Database Connectivity API), `java.sql` Core package

## 🖥️ Interactive Application Functionality
The CLI terminal engine translates dynamic menu inputs into structured transactional requests:
1. **Target Account Inspection:** Queries entire multi-table paths to fetch absolute asset records matching specific alphanumeric text constraints.
2. **Chronological Metric Tracking:** Compiles cumulative calculations tracking systemic usage metrics grouped inside specified timeframe constraints.
3. **Threshold Analytics:** Highlights highly active users exceeding high-volume borrowing caps using advanced database filtering structures.
4. **Active Liability Auditing:** Instantly isolates unreturned inventory logs by cross-referencing empty entry matrices (`IS NULL`).
