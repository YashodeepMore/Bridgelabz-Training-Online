#include <iostream>
#include <iomanip>
using namespace std;

int main() {
    int marks[3][3] = {
        {80, 70, 90},
        {60, 80, 70},
        {100, 90, 80}
    };

    cout << fixed << setprecision(2);

    for (int i = 0; i < 3; i++) {
        int sum = 0;
        for (int j = 0; j < 3; j++) {
            sum += marks[i][j];
        }
        cout << "Student " << i + 1 << " Avg: " << sum / 3.0 << "\n";
    }

    for (int j = 0; j < 3; j++) {
        int sum = 0;
        for (int i = 0; i < 3; i++) {
            sum += marks[i][j];
        }
        cout << "Subject " << j + 1 << " Avg: " << sum / 3.0 << "\n";
    }

    return 0;
}
