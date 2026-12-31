// Codeforces: https://codeforces.com/contest/2303/A
// Problem: The Last Piece
// Submission: https://codeforces.com/contest/2303/submission/403911741
// Language: C++23 (GCC 14-64, msys2)
// Submitted: 2026-12-28T15:04:06.000Z
// Rating: 800
#include <bits/stdc++.h>
using namespace std;
int main(){
    int t;
    cin>>t;
    while(t--){
        string s;
        cin>>s;
        if(s.back()=='L'){
            cout<<-1<<endl;
            continue;
        }
        long long x=1;
        for(int i=s.size()-1;i>=0;i--){
            if(s[i]=='S'){
                x=2*x+1;
            }
            else{
                x=x+1;
            }
        }
        cout<<x<<endl;
    }
}
