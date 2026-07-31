# FizzBuzz – Java 21 + TDD

## 📚 Exercise 1 – FizzBuzz

### 🎯 Objective

Implement a method that:

- Returns `"Fizz"` if the number is divisible by 3
- Returns `"Buzz"` if the number is divisible by 5
- Returns `"FizzBuzz"` if the number is divisible by both 3 and 5
- Returns the number itself (as `String`) otherwise

---

## 🧪 Approach: Test-Driven Development (TDD)

This exercise follows the **Red–Green–Refactor** cycle:

### 🔴 Red
Write a failing test for the required behavior.

### 🟢 Green
Implement the minimal amount of code to make the test pass.

### 🔵 Refactor
Improve readability and structure while keeping all tests green.

---

## 🛠 Technologies Used

- **Java 21**
- **Maven**
- **JUnit 5**
- **AssertJ**
- Parameterized tests (`@ParameterizedTest`)

---

## 📁 Project Structure

src
├── main/java/com/hw/FizzBuzz.java
└── test/java/com/hw/FizzBuzzTest.java


---

## ▶️ Run Tests

```bash
mvn clean test
```
## Example Test Cases
| Input | Output   |
| ----- | -------- |
| 3     | Fizz     |
| 5     | Buzz     |
| 15    | FizzBuzz |
| 7     | 7        |
| 30    | FizzBuzz |

# 📚 Leap Year Rules

A year is a leap year if:

Divisible by 4

❌ Not divisible by 100

✅ Unless also divisible by 400

Examples:
| Year | Result     | Reason                       |
| ---- | ---------- | ---------------------------- |
| 2000 | ✅ Leap     | divisible by 400             |
| 1900 | ❌ Not leap | divisible by 100 but not 400 |
| 2024 | ✅ Leap     | divisible by 4               |
| 2023 | ❌ Not leap | not divisible by 4           |
# 📁 Project Structure
src
├── main/java/com/hw/LeapYearCalculator.java
└── test/java/com/hw/LeapYearCalculatorTest.java


