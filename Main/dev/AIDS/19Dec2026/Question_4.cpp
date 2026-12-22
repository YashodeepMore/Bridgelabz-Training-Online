#include <iostream>
using namespace std;

int main() {
    int tags[7] = {3, 1, 3, 2, 1, 3, 4};
    bool counted[7] = {false};

    for (int i = 0; i < 7; i++) {
        if (counted[i]) {
            continue;
        }

        int count = 0;
        for (int j = i; j < 7; j++) {
            if (tags[i] == tags[j]) {
                count++;
                counted[j] = true;
            }
        }

        cout << tags[i] << " -> " << count << " player(s)\n";
    }

    return 0;
}
