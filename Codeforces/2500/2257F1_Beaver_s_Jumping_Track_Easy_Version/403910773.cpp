// Codeforces: https://codeforces.com/contest/2257/F1
// Problem: Beaver's Jumping Track (Easy Version)
// Submission: https://codeforces.com/contest/2257/submission/403910773
// Language: C++23 (GCC 14-64, msys2)
// Submitted: 2026-12-28T14:56:25.000Z
// Rating: 2500
#include <bits/stdc++.h>
using namespace std;
using ll = long long;
const int B = 32;
const ll INF = 4e18;
int n, q, x, sz = 1;
vector<int> d, s;
using Vec = array<ll, 5>;
using Mat = array<Vec, 5>;
vector<Mat> t;
Vec operator*(const Vec &v, const Mat &m) {
    Vec w{};
    for (int j = 0; j < x; j++) {
        w[j] = INF;
        for (int i = 0; i < x; i++) w[j] = min(w[j], v[i] + m[i][j]);
    }
    return w;
}
Mat operator*(const Mat &a, const Mat &b) {
    Mat c{};
    for (int i = 0; i < x; i++) c[i] = a[i] * b;
    return c;
}
Mat get(int i) {
    Mat m{};
    for (int a = 0; a < x; a++)
        for (int b = 0; b < x; b++) {
            if (a >= d[i]) m[a][b] = (b == a - d[i] ? 0 : INF);
            else m[a][b] = (ll)s[i] * ((max(0, d[i] + b - x - a) + x - 1) / x);
        }
    return m;
}
void build(int k) {
    Mat m{};
    for (int i = 0; i < x; i++) {
        m[i].fill(INF);
        m[i][i] = 0;
    }
    for (int i = k * B; i < min(n, (k + 1) * B); i++) m = m * get(i);
    t[sz + k] = m;
}
void pull(int v) {
    t[v] = t[2 * v] * t[2 * v + 1];
}
ll query(int l, int r) {
    Vec v;
    v.fill(INF);
    v[0] = 0;
    while (l < r && l % B) v = v * get(l++);
    int L = l / B, R = r / B;
    if (L < R) {
        vector<int> right;
        for (L += sz, R += sz; L < R; L /= 2, R /= 2) {
            if (L & 1) v = v * t[L++];
            if (R & 1) right.push_back(--R);
        }
        reverse(right.begin(), right.end());
        for (int u : right) v = v * t[u];
        l = r / B * B;
    }
    while (l < r) v = v * get(l++);
    ll res = INF;
    for (int a = 0; a < min(x, d[r]); a++)
        res = min(res, v[a] + (ll)s[r] * ((d[r] - 1 - a + x - 1) / x));
    return res;
}
int main() {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);
    cin >> n >> q >> x;
    d.resize(n);
    s.resize(n);
    for (int &v : d) cin >> v;
    for (int &v : s) cin >> v;
    while (sz * B < n) sz *= 2;
    t.resize(2 * sz);
    for (int i = 0; i < sz; i++) build(i);
    for (int i = sz - 1; i > 0; i--) pull(i);
    while (q--) {
        char c;
        int a, b;
        cin >> c >> a >> b;
        if (c == '?') {
            cout << query(a - 1, b - 1) << '\n';
        } else {
            (c == '1' ? d : s)[a - 1] = b;
            int k = (a - 1) / B;
            build(k);
            for (int v = (sz + k) / 2; v > 0; v /= 2) pull(v);
        }
    }
}
