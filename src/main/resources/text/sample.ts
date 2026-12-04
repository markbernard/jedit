// Explicit type annotations
let username: string = "Alex";
let age: number = 28;
let isLoggedIn: boolean = true;

// Arrays
let scores: number[] = [95, 88, 72];

// Type inference (TypeScript knows this is a string)
let greeting = "Hello, world!"; 

// Union types (allows more than one type)
let userId: string | number = 1042;
userId = "A-1042"; // Valid

interface User {
  id: number;
  name: string;
  email?: string; // Optional property
}

const newUser: User = {
  id: 1,
  name: "Jordan",
};

// Error: Property 'name' is missing
// const invalidUser: User = { id: 2 }; 

// Standard function with parameter and return types
function calculateTotal(price: number, taxRate: number = 0.05): number {
  return price + price * taxRate;
}

const total = calculateTotal(100); // Returns 105

// Function using an interface
function formatUser(user: User): string {
  return `User #${user.id}: ${user.name}`;
}

// <T> captures whatever type is passed into the function
function wrapInArray<T>(item: T): T[] {
  return [item];
}

const stringArray = wrapInArray("TypeScript"); // Inferred as string[]
const numberArray = wrapInArray(42);           // Inferred as number[]
