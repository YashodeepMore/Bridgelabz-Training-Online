#include <iostream>
using namespace std;

int main() {
    
    double n;
    cin>>n;

    double cess  = 4;

    // int amt[3] = {3e5, 7e5, 12e5};
    // int rt[4] = {0,5,10,15};

    double tax = 0;
    double total = 0;

    if(n<=3e5){
        tax = 0;
        total = 0;
    }
    else if(n>3e5 && n<=7e5){
        tax = (n-3e5)*0.05;
        total = tax + tax*0.04;
    }
    else if(n>7e5 && n<=12e5){
        tax = (n-7e5)*0.1;
        tax += 20000;
        total = tax + tax*0.04;
    }
    else{
        tax = (n-12e5)*0.15;
        tax += 70000;
        total = tax + tax*0.04;
    }

    cout<<"tax : "<<tax<<"\n";
    cout<<"cess : "<<tax*0.04<<"\n";
    cout<<"total_tax_after cees : "<<total<<"\n";

    return 0;
}
