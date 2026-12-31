// Codeforces: https://codeforces.com/contest/2301/D
// Problem: Blackboards
// Submission: https://codeforces.com/contest/2301/submission/404027072
// Language: C++23 (GCC 14-64, msys2)
// Submitted: 2026-12-29T15:06:32.000Z
// Rating: 1200
#include <bits/stdc++.h>
using namespace std;
long long solve(vector<long long> &a, vector<long long> &b){
    int n = a.size();
    int m = b.size();
    vector<long long> sumA(n+1, 0), sumB(m+1, 0);
    for(int i=0; i<n; i++){
        sumA[i+1] = sumA[i] + a[i];
    }
    for(int i=0; i<m; i++){
        sumB[i+1] = sumB[i] + b[i];
    }
    int lim = min(n-1, m);
    vector<long long> bestB(lim+1);
    for(int i=0; i<=lim; i++){
        if(i == 0){
            bestB[i] = sumB[1];
        }
        else if(i == m){
            bestB[i] = sumB[m];
        }
        else{
            bestB[i] = max(sumB[i], sumB[i+1]);
        }
    }
    vector<long long> before(lim+1), after(lim+1);
    before[0] = bestB[0];
    for(int i=1; i<=lim; i++){
        before[i] = max(before[i-1], sumA[i] + bestB[i]);
    }
    after[lim] = sumA[lim+1] + bestB[lim];
    for(int i=lim-1; i>=0; i--){
        after[i] = max(after[i+1], sumA[i+1] + bestB[i]);
    }
    long long ans = LLONG_MIN;
    for(int last=0; last<n; last++){
        long long best = before[min(last, lim)];
        if(last < lim){
            best = max(best, after[last+1] - a[last]);
        }
        ans = max(ans, a[last] + 2*best);
    }
    return ans;
}
int main(){
    ios::sync_with_stdio(false);
    cin.tie(0);
    int t;
    cin >> t;
    while(t--){
        int n, m;
        cin >> n >> m;
        vector<long long> a(n), b(m);
        for(int i=0; i<n; i++){
            cin >> a[i];
        }
        for(int i=0; i<m; i++){
            cin >> b[i];
        }
        sort(a.rbegin(), a.rend());
        sort(b.rbegin(), b.rend());
        long long endA = solve(a, b);
        long long endB = solve(b, a);
        cout << max(endA, endB) << "\n";
    }
}
