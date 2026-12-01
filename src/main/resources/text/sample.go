package main

import "fmt"

// User defines a basic data structure
type User struct {
    Name string
    Age  int
}

// Greet is a method attached to the User struct
func (u User) Greet() string {
    return fmt.Sprintf("Hello, my name is %s and I am %d years old.", u.Name, u.Age)
}

func main() {
    users := []User{
        {Name: "Alice", Age: 28},
        {Name: "Bob", Age: 34},
    }

    for _, user := range users {
        fmt.Println(user.Greet())
    }
}
