/**
 * Utility functions for the sample AI multi-language project.
 * This demonstrates basic JavaScript functionality.
 */

// Main function to demonstrate JavaScript capabilities
function main() {
    console.log("Hello from JavaScript!");
    console.log("This is the utils.js file in the multi-language project.");
    
    // Demonstrate some basic JavaScript features
    const numbers = [1, 2, 3, 4, 5];
    const squared = numbers.map(x => x ** 2);
    
    console.log(`Original numbers: ${numbers}`);
    console.log(`Squared numbers: ${squared}`);
    
    // Call utility functions
    const sum = calculateSum(numbers);
    console.log(`Sum of numbers: ${sum}`);
    
    const greeting = greet("JavaScript Developer");
    console.log(greeting);
    
    // Demonstrate async functionality
    demonstrateAsync();
}

/**
 * Calculate the sum of an array of numbers
 * @param {number[]} numbers - Array of numbers to sum
 * @returns {number} The sum of all numbers
 */
function calculateSum(numbers) {
    return numbers.reduce((acc, num) => acc + num, 0);
}

/**
 * Generate a greeting message
 * @param {string} name - Name to greet (default: "World")
 * @returns {string} Greeting message
 */
function greet(name = "World") {
    return `Hello, ${name}! Welcome to the JavaScript utilities.`;
}

/**
 * Demonstrate asynchronous JavaScript functionality
 */
async function demonstrateAsync() {
    console.log("Demonstrating async functionality...");
    
    try {
        const result = await simulateAsyncOperation();
        console.log(`Async result: ${result}`);
    } catch (error) {
        console.error("Error in async operation:", error);
    }
}

/**
 * Simulate an asynchronous operation
 * @returns {Promise<string>} A promise that resolves with a message
 */
function simulateAsyncOperation() {
    return new Promise((resolve) => {
        setTimeout(() => {
            resolve("Async operation completed successfully!");
        }, 1000);
    });
}

/**
 * Utility function to format arrays as strings
 * @param {Array} arr - Array to format
 * @returns {string} Formatted string representation
 */
function formatArray(arr) {
    return `[${arr.join(', ')}]`;
}

// Export functions for use in other modules (Node.js style)
if (typeof module !== 'undefined' && module.exports) {
    module.exports = {
        main,
        calculateSum,
        greet,
        demonstrateAsync,
        simulateAsyncOperation,
        formatArray
    };
}

// Run main function if this file is executed directly
if (typeof require !== 'undefined' && require.main === module) {
    main();
}
