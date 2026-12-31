// Codeforces: https://codeforces.com/contest/2301/F
// Problem: Prefix Pandemonium
// Submission: https://codeforces.com/contest/2301/submission/404050389
// Language: C++23 (GCC 14-64, msys2)
// Submitted: 2026-12-29T16:00:04.000Z
// Rating: 2200
#include <bits/stdc++.h>
using namespace std;
const long long mod=998244353;
int main(){
    ios::sync_with_stdio(false);
    cin.tie(0);
    int t;
    cin>>t;
    while(t--){
        int n,k;
        long long m;
        cin>>n>>k>>m;
        vector<long long> dp(k-n+1,0);
        dp[0]=1;
        long long ways=1;
        for(int c=1;c<=n;c++){
            long long x=m-c+1;
            ways=ways*x%mod;
            for(int j=1;j<=k-n;j++){
                dp[j]=(dp[j]+x*dp[j-1])%mod;
            }
        }
        cout<<ways*dp[k-n]%mod<<"\n";
    }
}
