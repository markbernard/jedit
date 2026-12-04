#include <iostream>
#include <string>

class Test {
private:
    int a;
    string b;
    
public:
    void test();
    Test();
    ~Test();
    
}

void Test::test() {
    std::cout << "test called" << std::endl;
}

Test::Test() {
    std::cout << "Constructor" << std::endl;
}

Test::~Test() {
    std::cout << "Destructor" << std::endl;
}

int main() {
    std::string name;
    int age;

    std::cout << "Enter your name: ";
    std::getline(std::cin, name); // Reads a full line of text

    std::cout << "Enter your age: ";
    std::cin >> age;

    std::cout << "Hello " << name << ", you are " << age << " years old." << std::endl;
    
    Test t;
    t.test();
    
    Test *t1 = new Test();
    t1->test();
    
    return 0;
}
