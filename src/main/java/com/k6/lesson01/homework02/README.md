# Lesson 01 – Homework02

## Build a Discount System

## 1. Objective

Build a flexible discount system using Java and Object-Oriented Programming (OOP).

The system supports multiple discount policies and can be extended without modifying existing discount implementations.

## 2. Supported Discount Policies

- NoDiscountImpl
- PercentageDiscountImpl
- FixedAmountDiscountImpl
- StudentDiscountImpl
- CustomDiscountImpl (Bonus Challenge)

## 3. Abstraction

The IDiscountPolicyService interface defines the common behavior of all discount policies through the applyDiscount(double originalPrice) method.

Each implementation receives the original price and returns the final price using its own discount rule.

## 4. Design Decisions

- Use an interface to define common discount behavior.
- Use polymorphism to execute different discount policies.
- Separate discount calculation logic from Main.
- Avoid if/else and switch statements for selecting discount types in the core calculation logic.
- Apply the Strategy Design Pattern.
- Use object composition and constructor injection in CustomDiscountImpl.

## 5. Reflection Questions

### Question 1: What is the abstraction in your design, and why did you choose it?

The abstraction is IDiscountPolicyService. It provides a common contract because all discount policies receive an original price and return a final price.

### Question 2: Where is polymorphism used in your solution?

Polymorphism is used in Main and DiscountCalculator. Different discount implementations are referenced through IDiscountPolicyService, and Java executes the appropriate implementation at runtime.

### Question 3: What code changed when Student Discount was added?

A new StudentDiscountImpl class was created, and Main was updated to demonstrate the new discount policy. The existing discount implementations and core calculation logic do not need to change.

### Question 4: How does your design demonstrate the Open/Closed Principle?

The system is open for extension through new discount implementations and closed for modification of existing discount implementations and core calculation logic.

### Question 5: What would happen if the business requested another discount type tomorrow?

A new class implementing IDiscountPolicyService can be created. The new implementation can then be passed to DiscountCalculator without modifying its calculation logic.

## 6. Bonus Challenge

CustomDiscountImpl combines two discount policies and applies them sequentially.

The first discount reduces the original price by 20%. The second discount subtracts 50,000 VND from the remaining price.

## 7. Test Results

Original Price: 100,000 VND

| Discount Type                       | Final Price |
| ----------------------------------- | ----------: |
| No Discount                         | 100,000 VND |
| Percentage Discount (10%)           |  90,000 VND |
| Fixed Amount Discount (100,000 VND) |       0 VND |
| Combo Discount                      |  30,000 VND |
| Student Discount (15%)              |  85,000 VND |

All five discount policies produced the expected results for this test price.

Process finished with exit code 0.

## 8. Technologies

- Java
- IntelliJ IDEA
- Git
- GitLab

## 9. How to Run

1. Open the project in IntelliJ IDEA.
2. Navigate to lesson01/homework02/Discount.
3. Open Main.jav method.
4. Check the outpa.
5. Run the mainut in the console.

## 10. Conclusion

This project demonstrates Abstraction, Encapsulation, Polymorphism, the Strategy Design Pattern, Object Composition, and the Open/Closed Principle.
