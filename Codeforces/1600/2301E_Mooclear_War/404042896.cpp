// Codeforces: https://codeforces.com/contest/2301/E
// Problem: Mooclear War
// Submission: https://codeforces.com/contest/2301/submission/404042896
// Language: C++23 (GCC 14-64, msys2)
// Submitted: 2026-12-29T15:38:18.000Z
// Rating: 1600
#include <bits/stdc++.h>
using namespace std;
int main(){
    ios::sync_with_stdio(false);
    cin.tie(0);
    int t;
    cin>>t;
    while(t--){
        int n,m;
        cin>>n>>m;
        vector<int> a(n),day(n,-1);
        for(int i=0;i<n;i++){
            cin>>a[i];
        }
        vector<vector<int>> adj(n);
        for(int i=0;i<m;i++){
            int u,v;
            cin>>u>>v;
            u--;
            v--;
            adj[u].push_back(v);
            adj[v].push_back(u);
        }
        int mx=*max_element(a.begin(),a.end());
        set<pair<int,int>> todo;
        for(int i=0;i<n;i++){
            if(a[i]==mx){
                day[i]=0;
                todo.insert({0,i});
            }
        }
        int ans=0;
        while(!todo.empty()){
            int u=todo.begin()->second;
            todo.erase(todo.begin());
            ans=day[u];
            for(int v:adj[u]){
                if(day[v]==-1){
                    day[v]=max(mx-a[v],day[u]+1);
                    todo.insert({day[v],v});
                }
            }
        }
        cout<<ans<<endl;
    }
}
