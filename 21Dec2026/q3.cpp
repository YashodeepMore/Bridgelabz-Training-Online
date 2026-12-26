#include <iostream>
#include<map>
using namespace std;

int main() {
    string time;
    cin>>time;

    int hrs = stoi(time.substr(0,2));
    int min = stoi(time.substr(3,2));

    float hrdeg = (hrs%12)*30 + min*0.5;
    float mindeg = min*6;

    float ans;
    if(hrdeg > mindeg){
        ans = hrdeg-mindeg;
    }
    else{
        ans = mindeg-hrdeg;
    }

    if(ans < 180) cout<<"angel : "<<ans;
    else {
        cout<<"angel : "<<ans-180;
    }


    return 0;
}
