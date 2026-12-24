# Credit Score Simulator

## Credit Assessment Application

Credit Score Simulator is a Java desktop application that allows a user to create fictional borrower profiles, add
credit accounts to those profiles, and generate a simulated credit score. The score is based on credit factors such as
payment history, credit utilization, and length of credit history. The application also explains how each factor
affected the final score.

This application is intended for students and people who want to understand the basic factors that may influence a
credit score. This project interests me because I am interested in Fintech, economics, and financial systems. I want
to learn how financial information can be represented using Java classes and transformed into an understandable
credit assessment.

The application allows users to:

- create fictional borrower profiles
- add multiple credit accounts to a borrower
- view all borrower profiles and a selected borrower's accounts
- calculate and visualize a simulated credit score
- view an explanation of the score factors
- save and load borrower profiles and credit accounts

## Project Scope

This project is intentionally small enough for a CPSC 210 project. It is a Java Swing desktop application with three
model classes, JSON persistence, and console and graphical user interfaces. It has no database, web service, login
system, machine learning, or connection to real credit bureaus.

The simulated score ranges from 300 to 850 and uses only three simplified factors:

- payment history: up to 220 points based on the number of missed payments
- credit utilization: up to 220 points based on total balance divided by total credit limit
- credit history: up to 110 points based on the age of the oldest account

The application starts with a base score of 300. These point values are an educational design for this project and are
not the formulas used by Equifax, Experian, TransUnion, FICO, CapitalOne, or any lender.

## User Stories

- As a user, I want to be able to add a borrower profile to my credit assessment system.
- As a user, I want to be able to view all borrower profiles in my credit assessment system.
- As a user, I want to be able to add multiple credit accounts to a selected borrower profile.
- As a user, I want to be able to generate an explainable simulated credit score for a selected borrower.
- As a user, I want the option to save all borrower profiles and their credit accounts so I can continue later.
- As a user, I want the option to load my saved borrower profiles and accounts and continue where I left off.

## Running the Application

Run `ui.Main` from VS Code to open the graphical Credit Score Simulator. Application data is saved to and loaded from
`data/credit-system.json`.

# Instructions for End User

- You can view the panel that displays the credit accounts that have already been added to a borrower by creating or
  selecting a borrower in the **Borrowers** panel and viewing the **Credit Accounts** table in the centre.
- You can generate the first required action related to the user story "adding multiple credit accounts to a borrower"
  by selecting a borrower, completing the **Add Credit Account** form, and clicking **Add Account**.
- You can generate the second required action related to the user story "adding multiple credit accounts to a borrower"
  by selecting a borrower and clicking **Generate Score** to calculate the score from that borrower's accounts.
- You can locate my visual component in the **Simulated Credit Score** panel on the right, where the coloured gauge and
  needle animate from 300 to the selected borrower's calculated score.
- You can save the state of my application by clicking **Save Data** in the top-right corner.
- You can reload the state of my application by clicking **Load Data** in the top-right corner.

## Phase 4: Task 2

The application reuses the `Event` and `EventLog` classes in the `model` package. Model events are logged when a
borrower is created and added to the system, when a credit account is added, and when a simulated score is calculated.
The console application prints the events when the user quits, and the GUI prints them when its process closes.

Representative output:

```
Borrower created: Alex
Borrower added to assessment system: Alex
Credit account added to Alex: Student Visa
Credit score calculated for Alex: 742
```

## Phase 4: Task 3

The UML class diagram is included in the project root as `UML_Design_Diagram.pdf`. It includes the application
classes, the `Writable` interface, subtyping relationships, associations, and multiplicities.

If I had more time, I would refactor score calculation into a separate `CreditScoreCalculator` class. This would
separate borrower storage from scoring rules and make the calculation easier to test and modify. I would also add a
repository abstraction for JSON persistence so the user interfaces would not coordinate directly with the reader and
writer classes. These changes would improve separation of responsibilities without adding new features.
