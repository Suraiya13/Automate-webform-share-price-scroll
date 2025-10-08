# JUnit Automation Project

This repository contains two automation tasks implemented using **JUnit** and **Selenium**:

1. Webform Automation for [Digital Unite Practice Webform](https://www.digitalunite.com/practice-webform-learners)  
2. Table Scraping from [DSE Latest Share Price](https://dsebd.org/latest_share_price_scroll_by_value.php)

---

## Task 1: Webform Automation

**URL:** [https://www.digitalunite.com/practice-webform-learners](https://www.digitalunite.com/practice-webform-learners)

**Steps Automated:**

1. Input all required fields.  
2. Click on the submit button.  
3. Assert that registration is successful.
4. 
### How to Run:
./gradlew test --tests WebformAutomation

### Report :
<img width="1634" height="930" alt="Screenshot 2025-10-08 195040" src="https://github.com/user-attachments/assets/897a8be1-25f1-4689-a0d1-586dbf43511e" />

### Demo video:  https://youtu.be/0MQbfNfj7fo

## Task 2: DSE Table Scraping

URL: https://dsebd.org/latest_share_price_scroll_by_value.php

### Steps Automated:

1.Scrape all table cell values.
2.Print values to console.
3.Save table data to a text file (DSE_Table_Data.txt).

### How to Run:
./gradlew test --tests DSETableScraper


### Report: 
<img width="1570" height="849" alt="Screenshot 2025-10-08 195111" src="https://github.com/user-attachments/assets/3ecd2068-9fc7-4aec-ae94-1ff7e7d9bddf" />

## Demo video: 
https://youtu.be/98lZm_8m_y0

### Dependencies

Java 21+
Selenium 4.35.0
JUnit 5.10+
ChromeDriver (compatible with installed Chrome version)
Gradle 8+

 


