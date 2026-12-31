// Codeforces: https://codeforces.com/contest/2303/C
// Problem: One-Step Shuffle
// Submission: https://codeforces.com/contest/2303/submission/403912756
// Language: C++23 (GCC 14-64, msys2)
// Submitted: 2026-12-28T15:12:26.000Z
// Rating: 1300
#include <bits/stdc++.h>
using namespace std;
int main(){
    ios::sync_with_stdio(false);
    cin.tie(0);
    int t;
    cin>>t;
    while(t--){
        int n;
        cin>>n;
        vector<long long> a(n),x(n),y(n);
        for(int i=0;i<n;i++) cin>>a[i];
        x[0]=0;
        y[0]=LLONG_MAX/2;
        for(int i=1;i<n;i++){
            x[i]=x[i-1]+abs(a[i]-a[i-1]);
            if(i>=2) x[i]=min(x[i],y[i-1]+abs(a[i]-a[i-2]));
            long long best=0;
            if(i>=2) best=x[i-2]+abs(a[i]-a[i-2]);
            if(i>=3) best=min(best,y[i-2]+abs(a[i]-a[i-3]));
            y[i]=best+abs(a[i]-a[i-1]);
        }
        cout<<min(x[n-1],y[n-1])<<"\n";
    }
}
