#!/usr/bin/env python3
"""
Main Python module for the sample AI multi-language project.
This demonstrates basic Python functionality.
"""

def main():
    """Main function to demonstrate Python capabilities."""
    print("Hello from Python!")
    print("This is the main.py file in the multi-language project.")
    
    # Demonstrate some basic Python features
    numbers = [1, 2, 3, 4, 5]
    squared = [x**2 for x in numbers]
    
    print(f"Original numbers: {numbers}")
    print(f"Squared numbers: {squared}")
    
    # Call a simple function
    result = calculate_sum(numbers)
    print(f"Sum of numbers: {result}")

def calculate_sum(numbers):
    """Calculate the sum of a list of numbers."""
    return sum(numbers)

def greet(name="World"):
    """Greet someone with a personalized message."""
    return f"Hello, {name}! Welcome to the Python module."

if __name__ == "__main__":
    main()
