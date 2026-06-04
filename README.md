# Final Project [automationexcersize.com]

Final project is a compiltaion of automated tests for automationexcersize.com website. AutomationExcersize is a website for testing purposes, with features for online shopping, user registration and product reviews.

## Dependencies
* Run on Windows 11 OS
* Ide for this project is InteliJ Idea 2026.1
* Browser needed is Firefox but also preferred is Chrome

## Instalation

Open terminal in IDE and git clone the repository

```
https://github.com/AnaM1705/FinalProject-automationexercise.com-.git
```

*java version "25"
*Apache Maven 3.9.11

## Executing program

Run all tests from terminal with 
```
mvn test
```
Run specific class from terminal with 
```
mvn test -Dtest="SignUpTest"
```
## Framework walkthrough
Packages
*Base - Contains classes used through the app
*Pages - Contains classes for each Page
*Tests - Contains test classes

Files
* pom.xml - Contains all dependencies used in the project (last updated: 1.6.2026)
* SignUpData.xlsx - Excel file used to read some data for DDT as an alternative
* TestCasesAndBugReport.xlsx - Excel file containing all test cases and bug reports in text format. Not all cases from the file are automated, the ones that are are marked with corresponding test case id and, if there is one, bug report id
* .gitignore - File used to store all items that are not pushed to github

## Naming convention
* Classes are written in camel case with first character in upper case
* Methods are written in camel case with first character in lower case
* Class objects are named the same as a class name with lower case for first character
* Test methods are named as test case names

## Other
* Test methods are kept clean
* Each test should have at least 2 assertions 

