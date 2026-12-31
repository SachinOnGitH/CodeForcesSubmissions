// Codeforces: https://codeforces.com/contest/2303/F2
// Problem: Second Derivative (Arbitrary Array)
// Submission: https://codeforces.com/contest/2303/submission/404216073
// Language: C++23 (GCC 14-64, msys2)
// Submitted: 2026-12-31T14:57:17.000Z
// Rating: 2500
#include <bits/stdc++.h>
using namespace std;
const long long M=(1LL<<61)-1;
long long mul(long long x,long long y){
    return (__int128)x*y%M;
}
long long power(long long x,long long e){
    long long r=1;
    while(e>0){
        if(e&1) r=mul(r,x);
        x=mul(x,x);
        e>>=1;
    }
    return r;
}
int main(){
    ios::sync_with_stdio(false);
    cin.tie(0);
    int t;
    cin>>t;
    while(t--){
        int n;
        cin>>n;
        vector<long long> a(n),b(n-2),s(n,0),p(n);
        for(int i=0;i<n;i++) cin>>a[i];
        for(int i=0;i<n-2;i++) cin>>b[i];
        sort(a.begin(),a.end());
        long long d=0;
        for(int i=2;i<n;i++){
            d=(d+b[i-2]+M)%M;
            s[i]=(s[i-1]+d)%M;
        }
        long long sa=0,ss=0,si=0;
        for(int i=0;i<n;i++){
            sa=(sa+a[i])%M;
            ss=(ss+s[i])%M;
            si=(si+i)%M;
        }
        long long inv=power(n,M-2);
        long long A=0,B=0,C=0;
        for(int i=0;i<n;i++){
            long long u=(i-mul(si,inv)+M)%M;
            long long v=(s[i]-mul(ss,inv)+M)%M;
            long long w=(a[i]-mul(sa,inv)+M)%M;
            A=(A+mul(u,u))%M;
            B=(B+2*mul(u,v))%M;
            C=(C+mul(v,v)-mul(w,w)+M)%M;
        }
        long long D=(mul(B,B)-mul(4,mul(A,C))+M)%M;
        long long root=power(D,(M+1)/4);
        long long half=power(2*A%M,M-2);
        bool found=false;
        for(long long r:{root,(M-root)%M}){
            long long y=mul((r-B+M)%M,half);
            long long x=mul((sa-ss-mul(y,si)+2*M)%M,inv);
            if(y>M/2) y-=M;
            if(x<1 || x>1000000000 || llabs(y)>1000000000) continue;
            long long cur=x,step=y;
            bool ok=true;
            for(int i=0;i<n;i++){
                if(cur<1 || cur>1000000000){
                    ok=false;
                    break;
                }
                p[i]=cur;
                cur+=step;
                if(i<n-2) step+=b[i];
            }
            if(!ok) continue;
            vector<long long> c=p;
            sort(c.begin(),c.end());
            if(c==a){
                found=true;
                break;
            }
        }
        if(!found){
            cout<<-1<<"\n";
            continue;
        }
        for(int i=0;i<n;i++) cout<<p[i]<<" ";
        cout<<"\n";
    }
}
