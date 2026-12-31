// Codeforces: https://codeforces.com/contest/2303/E
// Problem: Respected Bosses
// Submission: https://codeforces.com/contest/2303/submission/404216101
// Language: C++23 (GCC 14-64, msys2)
// Submitted: 2026-12-31T14:57:43.000Z
// Rating: 2100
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
        vector<int> c(n+1);
        for(int i=1;i<=n;i++) cin>>c[i];
        vector<vector<int>> adj(n+1);
        for(int i=1;i<n;i++){
            int u,v;
            cin>>u>>v;
            adj[u].push_back(v);
            adj[v].push_back(u);
        }
        int mx=*max_element(c.begin()+1,c.end());
        int boss=0;
        for(int i=1;i<=n;i++){
            if(c[i]!=mx) continue;
            if(boss==0) boss=i;
            if(adj[i].size()==1 && c[adj[i][0]]==mx) boss=i;
        }
        vector<int> order={boss},par(n+1,0),good(n+1,0),a(n+1,0);
        good[boss]=1;
        int cnt=1;
        bool ok=true;
        for(int i=0;i<n;i++){
            int u=order[i];
            for(int v:adj[u]){
                if(v==par[u]) continue;
                par[v]=u;
                order.push_back(v);
                int diff=c[u]-c[v];
                if(diff!=0 && diff!=1) ok=false;
                if(adj[v].size()==1 && diff!=1) ok=false;
                if(diff==1){
                    good[v]=1;
                    cnt++;
                }
            }
        }
        if(!ok || cnt!=mx){
            cout<<-1<<"\n";
            continue;
        }
        int val=1;
        for(int i=1;i<=n;i++){
            if(!good[i]) a[i]=val++;
        }
        for(int i=n-1;i>=0;i--){
            if(good[order[i]]) a[order[i]]=val++;
        }
        for(int i=1;i<=n;i++) cout<<a[i]<<" ";
        cout<<"\n";
    }
}
