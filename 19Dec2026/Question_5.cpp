#include <iostream>
using namespace std;

int main() {
    int seals[5] = {1, 2, 4, 5, 6};
    int n = 6;
    int actualSum = 0;

    for (int i = 0; i < 5; i++) {
        actualSum += seals[i];
    }

    int expectedSum = n * (n + 1) / 2;
    int missingNumber = expectedSum - actualSum;

    cout << "Missing Seal Number: " << missingNumber << "\n";

    return 0;
}
