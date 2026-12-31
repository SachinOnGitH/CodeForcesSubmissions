// Codeforces: https://codeforces.com/contest/2301/B
// Problem: Eating Contest
// Submission: https://codeforces.com/contest/2301/submission/404006686
// Language: C++23 (GCC 14-64, msys2)
// Submitted: 2026-12-29T14:42:31.000Z
// Rating: 800
#include <bits/stdc++.h>
using namespace std;
int main(){
    int t;
    cin>>t;
    while(t--){
        int n,m,x,y;
        cin>>n>>m>>x>>y;
        if(x==1 || y==1 || x==n || y==m || (n*m)%2==0){
            cout<<"Alice"<<endl;
        }
        else{
            cout<<"Bob"<<endl;
        }
    }
}
