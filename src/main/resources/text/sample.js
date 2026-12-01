const greeting = "Hello";
let userName = "Alex";

userName = "Jordan"; // Reassigning a 'let' variable
console.log(`${greeting}, ${userName}!`); // Output: Hello, Jordan!

function checkAccess(age) {
  if (age >= 18) {
    return "Access granted.";
  } else {
    return "Access denied. Must be 18 or older.";
  }
}

console.log(checkAccess(21)); // Output: Access granted.

const prices = [10, 25, 40, 5];

// Keep prices 20 or higher, then apply a 10% discount
const discounted = prices
  .filter(price => price >= 20)
  .map(price => price * 0.9);

console.log(discounted); // Output: [22.5, 36]
