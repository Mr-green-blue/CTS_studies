# CTS Studies

This repository contains design patterns and data structures & algorithms implemented as part of learning from CTS FSE.

## Project Structure

The project is structured into two main packages under the `src` directory:

1. **Design Patterns**: Implemented design patterns for software engineering.
2. **Data Structures and Algorithms**: Implemented search algorithms and recursive forecasting models.

---

## 1. Design Patterns

Located in [src/DesignPatterns](file:///Users/kishorev/Documents/Design%20pattern/src/DesignPatterns)

### Factory Method Pattern

Located in [FactoryMethodPatternExample](file:///Users/kishorev/Documents/Design%20pattern/src/DesignPatterns/FactoryMethodPatternExample)

Defines an interface or abstract class for creating an object, letting subclasses decide which class to instantiate.

- **Interface**: [Document](file:///Users/kishorev/Documents/Design%20pattern/src/DesignPatterns/FactoryMethodPatternExample/Document.java)
- **Creator Class**: [DocumentFactory](file:///Users/kishorev/Documents/Design%20pattern/src/DesignPatterns/FactoryMethodPatternExample/DocumentFactory.java)
- **Concrete Creators**:
  - [PdfFactory](file:///Users/kishorev/Documents/Design%20pattern/src/DesignPatterns/FactoryMethodPatternExample/PdfFactory.java)
  - [WordFactory](file:///Users/kishorev/Documents/Design%20pattern/src/DesignPatterns/FactoryMethodPatternExample/WordFactory.java)
  - [ExcelFactory](file:///Users/kishorev/Documents/Design%20pattern/src/DesignPatterns/FactoryMethodPatternExample/ExcelFactory.java)
- **Concrete Products**:
  - [PdfDocument](file:///Users/kishorev/Documents/Design%20pattern/src/DesignPatterns/FactoryMethodPatternExample/PdfDocument.java)
  - [WordDocument](file:///Users/kishorev/Documents/Design%20pattern/src/DesignPatterns/FactoryMethodPatternExample/WordDocument.java)
  - [ExcelDocument](file:///Users/kishorev/Documents/Design%20pattern/src/DesignPatterns/FactoryMethodPatternExample/ExcelDocument.java)

### Singleton Pattern

Located in [Singleton](file:///Users/kishorev/Documents/Design%20pattern/src/DesignPatterns/Singleton)

Ensures a class has only one instance and provides a global point of access to it.

- **Class**: [Singleton](file:///Users/kishorev/Documents/Design%20pattern/src/DesignPatterns/Singleton/Singleton.java)

---

## 2. Data Structures and Algorithms

Located in [src/DataStructureAndAlgorithm](file:///Users/kishorev/Documents/Design%20pattern/src/DataStructureAndAlgorithm)

### E-commerce Search

Located in [EcommerceSearch](file:///Users/kishorev/Documents/Design%20pattern/src/DataStructureAndAlgorithm/EcommerceSearch)

Simulates searching for products in an e-commerce platform using different search algorithms.

- **Product Class**: [Product](file:///Users/kishorev/Documents/Design%20pattern/src/DataStructureAndAlgorithm/EcommerceSearch/Product.java)
- **Linear Search**: [LinearSearch](file:///Users/kishorev/Documents/Design%20pattern/src/DataStructureAndAlgorithm/EcommerceSearch/LinearSearch.java) (O(n) time complexity)
- **Binary Search**: [BinarySearch](file:///Users/kishorev/Documents/Design%20pattern/src/DataStructureAndAlgorithm/EcommerceSearch/BinarySearch.java) (O(log n) time complexity, assumes array is sorted by Product ID)

### Financial Forecasting

Located in [FinancialForecasting](file:///Users/kishorev/Documents/Design%20pattern/src/DataStructureAndAlgorithm/FinancialForecasting)

Calculates the future value of an investment using recursive predictions.

- **Recursive Forecasting**: [predictAmount](file:///Users/kishorev/Documents/Design%20pattern/src/DataStructureAndAlgorithm/FinancialForecasting/predictAmount.java)

---

## Driver Program

The main entry point is [Main.java](file:///Users/kishorev/Documents/Design%20pattern/src/Main.java), which contains commented-out block sections to run and demonstrate the different implementations.

---

## How to Compile and Run

To keep the source directories clean, all compiled files (`.class`) should be redirected to an output directory (`out/`) using the `-d` flag.

### Option 1: Running from the Project Root Directory

If you are in the root directory:

1. **Compile**:
   ```bash
   javac -d out -sourcepath src src/Main.java
   ```
2. **Run**:
   ```bash
   java -cp out Main
   ```

### Option 2: Running from the `src` Directory

If you are inside the `src` directory:

1. **Compile**:
   ```bash
   javac -d ../out Main.java
   ```
2. **Run**:
   ```bash
   java -cp ../out Main
   ```
