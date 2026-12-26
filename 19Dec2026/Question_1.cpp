#include <iostream>
#include <iomanip>
using namespace std;

int main() {
    int units[6] = {180, 220, 195, 310, 275, 200};
    int total = 0, peakMonth = 1;

    for (int i = 0; i < 6; i++) {
        total += units[i];
        if (units[i] > units[peakMonth - 1]) {
            peakMonth = i + 1;
        }
    }

    double average = total / 6.0;
    int count = 0;

    for (int i = 0; i < 6; i++) {
        if (units[i] > average) {
            count++;
        }
    }

    cout << fixed << setprecision(2);
    cout << "6-Month Average       : " << average << " units\n";
    cout << "Peak Month            : Month " << peakMonth
         << " (" << units[peakMonth - 1] << " units)\n";
    cout << "Above-Average Mos     : " << count << "\n";

    return 0;
}
