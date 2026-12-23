#include <iostream>
using namespace std;

int main() {
    int arr[6] = {10, 20, 30, 40, 50, 60};
    int n = 6, k = 2;

    k = k % n;

    for(int i = k; i < n; i++) {
        cout << arr[i] << " ";
    }

    for(int i = 0; i < k; i++) {
        cout << arr[i] << " ";
    }

    return 0;
}