#include <iostream>
#include<map>
using namespace std;

int main() {
    char d;
    float W;
    bool haz=0;
    bool pri=0;

    map<char,int> mp;
    mp['N'] = 12;
    mp['S'] = 15;
    mp['E'] = 18;
    mp['W'] = 14;

    string t1, t2;
    cin>>d>>W>>t1>>t2;

    if(t1 == "YES" || t1 == "yes" || t1=="Yes"){
        haz=1;
    }
    if(t2 == "YES" || t2 == "yes" || t2 =="Yes"){
        pri=1;
    }

    float zbc = W*mp[d];
    float hevfee =0;
    if(W>50) hevfee = zbc*0.1;
    float hzzcost =0;
    if(haz) hzzcost = 500;
    float priority_total = 0;
    if(pri) priority_total = (zbc+hevfee+hzzcost)*1.25;

    cout<<"Zone Base Charge : Rs "<<zbc<<"\n";
    cout<<"Heavy Fee (10%) : Rs "<<hevfee<<"\n";
    cout<<"Hazard Escort Fee : Rs "<<hzzcost<<"\n";
    cout<<"Priority Total : Rs "<<priority_total<<"\n";


    return 0;
}
