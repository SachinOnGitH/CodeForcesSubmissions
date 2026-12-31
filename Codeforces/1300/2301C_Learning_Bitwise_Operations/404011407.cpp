// Codeforces: https://codeforces.com/contest/2301/C
// Problem: Learning Bitwise Operations
// Submission: https://codeforces.com/contest/2301/submission/404011407
// Language: C++23 (GCC 14-64, msys2)
// Submitted: 2026-12-29T14:47:07.000Z
// Rating: 1300
#include <bits/stdc++.h>
using namespace std;
int main(){
    ios::sync_with_stdio(false);
    cin.tie(0);
    int t;
    cin>>t;
    while(t--){
        int n,k;
        cin>>n>>k;
        vector<int> a(n),b(n);
        for(int i=0;i<n;i++) cin>>a[i];
        int d=(1<<20)-1;
        for(int bit=19;bit>=0;bit--){
            int nd=d^(1<<bit);
            for(int i=0;i<n;i++) b[i]=a[i]&~nd;
            sort(b.begin(),b.end());
            for(int i=0;i+k-1<n;i++){
                if(b[i]==b[i+k-1]){
                    d=nd;
                    break;
                }
            }
        }
        cout<<d<<"\n";
    }
}
