// Codeforces: https://codeforces.com/contest/2303/D2
// Problem: Monkey on Trees (Hard Version)
// Submission: https://codeforces.com/contest/2303/submission/404216483
// Language: C++23 (GCC 14-64, msys2)
// Submitted: 2026-12-31T15:03:08.000Z
// Rating: 1700
#include <bits/stdc++.h>
using namespace std;
typedef long long ll;
int main(){
    ios::sync_with_stdio(0);
    cin.tie(0);
    int t;
    cin>>t;
    while(t--){
        int n,k;
        cin>>n>>k;
        vector<ll> a(n);
        for(int i=0;i<n;i++){
            ll x,h;
            cin>>x>>h;
            a[i]=x+h;
        }
        ll d=a[n-1]-a[0];
        if(d<=1){
            cout<<max(d,0LL)<<'\n';
            continue;
        }
        if(d-1>n-2){
            cout<<-1<<'\n';
            continue;
        }
        int m=d-1;
        vector<int> c(m+1,0);
        for(int i=1;i<n-1;i++){
            ll v=a[i]-a[0];
            if(v<1 || v>m) continue;
            if(v==1) c[1]++;
            else if(c[v-1]){
                c[v-1]--;
                c[v]++;
            }
        }
        if(c[m]>k) cout<<d<<'\n';
        else cout<<-1<<'\n';
    }
}
