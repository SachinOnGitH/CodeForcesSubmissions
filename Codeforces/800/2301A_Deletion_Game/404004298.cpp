// Codeforces: https://codeforces.com/contest/2301/A
// Problem: Deletion Game
// Submission: https://codeforces.com/contest/2301/submission/404004298
// Language: C++23 (GCC 14-64, msys2)
// Submitted: 2026-12-29T14:40:13.000Z
// Rating: 800
#include <bits/stdc++.h>
using namespace std;
int main(){
    int t;
    cin>>t;
    while(t--){
        int n;
        cin>>n;
        vector<int> a(n);
        for(int i=0;i<n;i++) cin>>a[i];
        int ans=0;
        for(int k=0;k<n;k++){
            bool ok=false;
            for(int i=0;i<k;i++){
                for(int j=i;j<k;j++){
                    if(a[i]+a[j]==a[k]) ok=true;
                }
            }
            if(ok) ans++;
        }
        cout<<ans<<endl;
    }
}
