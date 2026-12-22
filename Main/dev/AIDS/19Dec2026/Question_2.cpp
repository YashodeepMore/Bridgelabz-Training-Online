#include <iostream>
using namespace std;

int main() {
    int readings[6] = {4, -15, 6, 9, 7, 11};
    bool spikeFound = false;

    for (int i = 0; i < 6; i++) {
        if (readings[i] < -10) {
            cout << "Skipped Glitch : " << readings[i] << " C\n";
        }
        else if (readings[i] > 8) {
            cout << "Danger Spike Halted at Reading #" << i + 1
                 << " (" << readings[i] << " C)\n";
            spikeFound = true;
            break;
        }
    }

    if (!spikeFound) {
        cout << "All Safe\n";
    }

    return 0;
}
