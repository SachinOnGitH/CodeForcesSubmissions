// Codeforces: https://codeforces.com/contest/2303/B
// Problem: Ooowl
// Submission: https://codeforces.com/contest/2303/submission/403912148
// Language: C++23 (GCC 14-64, msys2)
// Submitted: 2026-12-28T15:07:25.000Z
// Rating: 1100
#include <bits/stdc++.h>
using namespace std;
int main(){
    ios::sync_with_stdio(false);
    cin.tie(0);
    int t;
    cin>>t;
    while(t--){
        int n,k;
        string s;
        cin>>n>>k>>s;
        int last=-1;
        for(int i=0;i<n;i++){
            if(s[i]=='l') last=i;
        }
        int o=0,ans=0;
        for(int i=0;i<n-1;i++){
            int left=k;
            if(s[i]!='w') left--;
            if(last<=i) left--;
            if(left>=0){
                int cnt=o+min(left,i-o);
                if(cnt>0) ans=max(ans,cnt+2);
            }
            if(s[i]=='o') o++;
        }
        cout<<ans<<"\n";
    }
}
