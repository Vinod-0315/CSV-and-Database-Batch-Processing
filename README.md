# CSV and Database Batch Processing

A Spring Boot project demonstrating **batch processing of Employee data** with conversions between **CSV files and relational databases** using **Spring Batch** and **Spring Data JPA**.

---

## Repository Name Suggestion

`csv-database-batch`

> Handles both CSV → Database and Database → CSV conversions

---

## Key Highlights

* **CSV → Database** conversion using Spring Batch
* **Database → CSV** extraction using Spring Batch
* Chunk-based processing with `ItemReader`, `ItemProcessor`, `ItemWriter`
* Job execution monitored via `JobListener`
* Supports multiple databases (Oracle, MySQL, H2)
* Verification through database GUIs (MySQL Workbench, H2 console)

---

## Features

* **CSV → Database:** Read Employee data from CSV file (`Employee_Info.csv`) and persist into database using Spring Data JPA repository (`IEmployee`)
* **Database → CSV:** Export Employee data from database to CSV file programmatically
* Efficient batch processing using chunk-based Spring Batch jobs
* Process data programmatically via `EmpProcessor`
* Supports automated jobs with `JobListener`

---

## CSV File Structure (for CSV → DB)

```
empno, empname, empadd, empsal, empdeptno, empgender
```

Place the CSV file in `src/main/resources`.

## Output CSV Structure (for DB → CSV)

```
empno, empname, empadd, empsal, empdeptno, empgender
```

Output CSV will be saved in `output/Employee_Output.csv` (configurable in properties).

---

## How to Run

1. **Clone the repository**

```bash
https://github.com/Vinod-0315/CSV-and-Database-Batch-Processing.git
cd csv-database-batch
```

2. **Configure database**

* Edit `application.properties` to set your database credentials

3. **Run the project**

* Using Maven:

```bash
mvn spring-boot:run
```

* Or from your IDE: run the main class

> Both batch jobs (CSV → DB and DB → CSV) can be triggered automatically via Spring Batch job configuration.

---

## Author

Vinod Lucky
