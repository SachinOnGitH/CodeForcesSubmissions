// Codeforces: https://codeforces.com/contest/2303/D1
// Problem: Monkey on Trees (Easy Version)
// Submission: https://codeforces.com/contest/2303/submission/403914206
// Language: C++23 (GCC 14-64, msys2)
// Submitted: 2026-12-28T15:24:50.000Z
// Rating: 1400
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
        vector<long long> v(n);
        for(int i=0;i<n;i++){
            long long x,h;
            cin>>x>>h;
            v[i]=x+h;
        }
        vector<long long> c=v;
        sort(c.begin(),c.end());
        c.erase(unique(c.begin(),c.end()),c.end());
        int m=c.size();
        vector<int> f(m+1,1e9),e(m,1e9);
        int d=0;
        for(int i=0;i<n;i++){
            int p=lower_bound(c.begin(),c.end(),v[i])-c.begin();
            if(i>0){
                d=1e9;
                for(int j=m-p;j>0;j-=j&-j) d=min(d,f[j]);
                if(p>0 && c[p-1]==v[i]-1) d=min(d,e[p-1]+1);
            }
            if(d<1e9){
                e[p]=min(e[p],d);
                for(int j=m-p;j<=m;j+=j&-j) f[j]=min(f[j],d);
            }
        }
        cout<<(d<1e9?d:-1)<<"\n";
    }
}
