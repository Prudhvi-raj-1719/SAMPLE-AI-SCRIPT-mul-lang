#include <iostream>
#include <vector>
#include <numeric>
#include <algorithm>
#include <string>

/**
 * Calculator utilities for the sample AI multi-language project.
 * This demonstrates basic C++ functionality.
 */

class Calculator {
private:
    std::vector<double> numbers;

public:
    // Constructor
    Calculator() {
        std::cout << "Calculator initialized!" << std::endl;
    }
    
    // Add a number to the calculator
    void addNumber(double num) {
        numbers.push_back(num);
    }
    
    // Add multiple numbers
    void addNumbers(const std::vector<double>& nums) {
        numbers.insert(numbers.end(), nums.begin(), nums.end());
    }
    
    // Calculate sum of all numbers
    double calculateSum() const {
        return std::accumulate(numbers.begin(), numbers.end(), 0.0);
    }
    
    // Calculate average of all numbers
    double calculateAverage() const {
        if (numbers.empty()) return 0.0;
        return calculateSum() / numbers.size();
    }
    
    // Find maximum value
    double findMax() const {
        if (numbers.empty()) return 0.0;
        return *std::max_element(numbers.begin(), numbers.end());
    }
    
    // Find minimum value
    double findMin() const {
        if (numbers.empty()) return 0.0;
        return *std::min_element(numbers.begin(), numbers.end());
    }
    
    // Get count of numbers
    size_t getCount() const {
        return numbers.size();
    }
    
    // Clear all numbers
    void clear() {
        numbers.clear();
    }
    
    // Display all numbers
    void displayNumbers() const {
        std::cout << "Numbers: [";
        for (size_t i = 0; i < numbers.size(); ++i) {
            std::cout << numbers[i];
            if (i < numbers.size() - 1) std::cout << ", ";
        }
        std::cout << "]" << std::endl;
    }
    
    // Get squared values
    std::vector<double> getSquaredValues() const {
        std::vector<double> squared;
        squared.reserve(numbers.size());
        
        std::transform(numbers.begin(), numbers.end(), 
                      std::back_inserter(squared),
                      [](double x) { return x * x; });
        
        return squared;
    }
};

// Utility functions
void greet(const std::string& name = "World") {
    std::cout << "Hello, " << name << "! Welcome to the C++ calculator." << std::endl;
}

void demonstrateCalculator() {
    std::cout << "Hello from C++!" << std::endl;
    std::cout << "This is the calc.cpp file in the multi-language project." << std::endl;
    
    // Create calculator instance
    Calculator calc;
    
    // Add some numbers
    std::vector<double> testNumbers = {1.0, 2.0, 3.0, 4.0, 5.0};
    calc.addNumbers(testNumbers);
    
    // Display operations
    calc.displayNumbers();
    
    std::cout << "Sum: " << calc.calculateSum() << std::endl;
    std::cout << "Average: " << calc.calculateAverage() << std::endl;
    std::cout << "Max: " << calc.findMax() << std::endl;
    std::cout << "Min: " << calc.findMin() << std::endl;
    std::cout << "Count: " << calc.getCount() << std::endl;
    
    // Show squared values
    auto squared = calc.getSquaredValues();
    std::cout << "Squared values: [";
    for (size_t i = 0; i < squared.size(); ++i) {
        std::cout << squared[i];
        if (i < squared.size() - 1) std::cout << ", ";
    }
    std::cout << "]" << std::endl;
}

// Main function
int main() {
    greet("C++ Developer");
    demonstrateCalculator();
    
    std::cout << "\nC++ calculator demonstration completed!" << std::endl;
    return 0;
}
