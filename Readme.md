# ZigWheels Automation Project

## Project Description
This project automates the ZigWheels website using Selenium WebDriver.
It extracts:
- Upcoming Honda bikes under ₹4 lakh
- Used cars from Chennai

The extracted data is exported into an Excel file with multiple sheets.

---

## Tech Stack
- Java
- Selenium WebDriver
- TestNG
- Maven
- Apache POI (Excel handling)

---

## Features
- Dynamic element handling using explicit waits
- Price filtering logic (< ₹4 lakh)
- Handles multiple price formats (Lakh, Rupees, Not Announced)
- Multi-sheet Excel export (Bikes & Cars)
- Handles dropdown navigation and dynamic UI issues

---

## Test Workflow
1. Navigate to ZigWheels
2. Go to New Bikes → Upcoming Bikes
3. Select Honda
4. Extract bike details (name, price, launch date)
5. Filter bikes under ₹4 lakh
6. Navigate to Used Cars → Chennai
7. Extract car names
8. Export data into Excel

---

## Output
- Excel file generated with:
  - Sheet 1: Bikes
  - Sheet 2: Cars

---

## Challenges Faced
- ElementClickInterceptedException → solved using JavaScript click
- Dynamic loading issues → handled using explicit waits
- Price parsing issues → handled multiple formats
- Dropdown interaction issues → handled using Actions class

---

## How to Run
```bash
mvn clean test