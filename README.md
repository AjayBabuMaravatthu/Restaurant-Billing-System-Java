# Restaurant-Billing-System-Java
A console-based restaurant billing application built with core Java only. It replaces manual order taking and hand-written bills with a quick and accurate process: display the menu, take orders by item number, calculate the tax and print a neat bill.
> Mini project for **Object Oriented Programming in Java (CSEL202)**, Vasireddy Venkatadri International Technological University, Nambur, Andhra Pradesh.
Features
Display Menu: shows item number, name, category and price.
Order Food: select items by number and enter the quantity; add or remove items before confirming.
Calculate Amount: cost of each item, subtotal and tax are worked out automatically.
Generate Bill: prints a bill with bill number, date and time, every item with quantity, price and total, and the grand total.
Input Validation: invalid item numbers and wrong quantities are handled with custom exceptions.
Java Concepts Used
Concept	Where
Classes, objects, encapsulation, constructors	All classes (private fields, getters, constructors)
Inheritance	`Starter`, `MainCourse`, `Dessert`, `Beverage` extend `MenuItem`
Polymorphism	Overridden `getCategory()` and `getTaxRate()` (beverages 12%, food 5%)
Collections	`HashMap` for the menu, `ArrayList` for ordered items
Loops and conditionals	Main menu loop and `switch` in `RestaurantBillingSystem`
Exception handling	`InvalidItemException`, `InvalidQuantityException`
Project Structure
```
Restaurant-Billing-System-Java/
├── RestaurantBillingSystem.java   # main class (menu loop, user input)
├── MenuItem.java                  # abstract base class for dishes
├── Starter.java
├── MainCourse.java
├── Dessert.java
├── Beverage.java
├── Menu.java                      # HashMap of menu items
├── Order.java                     # ArrayList of order lines
├── OrderLine.java                 # item + quantity
├── Bill.java                      # calculates and prints the bill
├── InvalidItemException.java
├── InvalidQuantityException.java
├── .gitignore
└── README.md
```
How to Run
Requires JDK 8 or later (tested on JDK 21).
```bash
javac *.java
java RestaurantBillingSystem
```
Sample Bill
```
========================================================
               TASTY BITES RESTAURANT
                  CUSTOMER BILL
========================================================
Bill No : 1001
Date    : 01-12-2026 12:51
--------------------------------------------------------
No.  Item                       Qty     Price      Total
--------------------------------------------------------
101  Veg Spring Rolls             1    120.00     120.00
401  Masala Tea                   3     30.00      90.00
203  Butter Naan                  4     40.00     160.00
--------------------------------------------------------
Subtotal                                       370.00
Tax (5% food, 12% beverages)                    24.80
--------------------------------------------------------
GRAND TOTAL (Rs.)                              394.80
========================================================
```
Team
Batch 2, Branch CAD-03
Team Member	Roll No.
TM1 (M.AJAY BABU)--2025DADBT10157;
TM2 (M.NAGA SAI)--2025DADBT10158;
TM3 (M. MADHU LATHA)--2025DADBT10159;
TM4 (M. DEVA VENKATA MANI CHARAN)--2025DADBT10160;
TM5 (M. PRASHANT)--2025DADBT10162
