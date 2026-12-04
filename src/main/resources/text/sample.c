#include <stdio.h>

// Function declaration
int calculateSum(int limit);

int main() {
    int max = 10;
    int total = calculateSum(max);

    printf("The sum of numbers from 1 to %d is: %d\n", max, total);
    return 0;
}

// Function definition
int calculateSum(int limit) {
    int sum = 0;
    for (int i = 1; i <= limit; i++) {
        sum += i;
    }
    return sum;
}
