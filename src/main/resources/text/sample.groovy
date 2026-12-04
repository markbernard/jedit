import groovy.json.JsonOutput
import groovy.json.JsonSlurper

// 1. Variables & String Interpolation (GStrings)
def appName = "Inventory Manager"
int itemCount = 3
println "Welcome to ${appName}! Processing ${itemCount} items...\n"

// 2. Lists, Maps, and Closures
def inventory = [
    [name: "Laptop", price: 1200, inStock: true],
    [name: "Mouse",  price: 25,   inStock: true],
    [name: "Monitor", price: 300, inStock: false]
]

// Filter and transform using closures ('it' is the default implicit parameter)
def availableItems = inventory
    .findAll { it.inStock }
    .collect { "${it.name}: \$${it.price}" }

println "Available Items: ${availableItems.join(', ')}"

// 3. Classes & Methods (Getters/Setters and Constructors are auto-generated)
class Order {
    String customer
    List<Map> items

    def calculateTotal() {
        items.sum { it.price } ?: 0
    }
}

def order = new Order(customer: "Alex", items: inventory.findAll { it.inStock })
println "Order total for ${order.customer}: \$${order.calculateTotal()}\n"

// 4. Native JSON Serialization & Parsing
def jsonString = JsonOutput.toJson(order)
println "Serialized JSON:\n${JsonOutput.prettyPrint(jsonString)}"

def parsed = new JsonSlurper().parseText(jsonString)
assert parsed.customer == "Alex"
