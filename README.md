# Sample AI Multi-Language Project

This project demonstrates a multi-language codebase with implementations in Python, JavaScript, C++, and Java. Each language showcases its unique features while maintaining similar functionality across all implementations.

## Project Structure

```
sample-ai-mul-lang/
├── src/
│   ├── main.py      # Python implementation
│   ├── utils.js     # JavaScript utilities
│   ├── calc.cpp     # C++ calculator
│   └── App.java     # Java application
└── README.md        # This file
```

## Languages and Features

### Python (`src/main.py`)
- **Features**: List comprehensions, f-strings, function definitions
- **Functionality**: Basic arithmetic operations, number processing
- **Run**: `python3 src/main.py`

### JavaScript (`src/utils.js`)
- **Features**: ES6+ syntax, async/await, arrow functions, promises
- **Functionality**: Array operations, asynchronous programming demonstration
- **Run**: `node src/utils.js`

### C++ (`src/calc.cpp`)
- **Features**: Classes, STL containers, algorithms, lambda expressions
- **Functionality**: Calculator class with mathematical operations
- **Compile & Run**: 
  ```bash
  g++ -std=c++11 src/calc.cpp -o calc
  ./calc
  ```

### Java (`src/App.java`)
- **Features**: OOP concepts, streams, functional interfaces, lambda expressions
- **Functionality**: Number processing with modern Java features
- **Compile & Run**:
  ```bash
  javac src/App.java
  java -cp src App
  ```

## Common Functionality

All implementations demonstrate:
- Basic arithmetic operations (sum, average, min, max)
- Array/list processing
- Number squaring operations
- Greeting functions
- Modern language features

## Getting Started

### Prerequisites
- **Python**: Python 3.6+ installed
- **JavaScript**: Node.js installed
- **C++**: GCC or Clang compiler with C++11 support
- **Java**: JDK 8+ installed

### Running Each Implementation

1. **Python**:
   ```bash
   python3 src/main.py
   ```

2. **JavaScript**:
   ```bash
   node src/utils.js
   ```

3. **C++**:
   ```bash
   g++ -std=c++11 src/calc.cpp -o calc
   ./calc
   ```

4. **Java**:
   ```bash
   javac src/App.java
   java -cp src App
   ```

## Expected Output

Each program will output:
- A greeting message
- Demonstration of basic operations with numbers [1, 2, 3, 4, 5]
- Sum, average, min, max calculations
- Squared values
- Language-specific feature demonstrations

## Language-Specific Features Demonstrated

### Python
- List comprehensions: `[x**2 for x in numbers]`
- F-string formatting: `f"Sum of numbers: {result}"`
- Default parameters and docstrings

### JavaScript
- Modern ES6+ features: arrow functions, template literals
- Asynchronous programming with async/await
- Promise-based operations
- Module exports (Node.js style)

### C++
- Object-oriented programming with classes
- STL containers and algorithms
- Lambda expressions and std::transform
- Memory-efficient operations with reserve()

### Java
- Stream API for functional programming
- Lambda expressions and method references
- Functional interfaces
- Modern Java collection operations

## Educational Purpose

This project serves as:
- A comparison of syntax and approaches across different programming languages
- An example of implementing similar functionality in multiple paradigms
- A demonstration of modern features in each language
- A starting point for multi-language development projects

## Contributing

Feel free to extend this project by:
- Adding more languages
- Implementing additional mathematical operations
- Adding unit tests for each language
- Creating build scripts or automation

## License

This project is created for educational purposes and is free to use and modify.
