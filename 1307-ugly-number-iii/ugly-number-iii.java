class Solution {
    public long hcf(long a, long b){
        while(b!=0){
            long temp = a%b;
            a=b;
            b=temp;
        }
        return a;
    }
    public long lcm(long a, long b){
        return (a*b)/hcf(a, b);
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
        long low =1;
        long high = 2_000_000_000L;

    long ab = lcm(a, b);
    long bc= lcm(b,c);
    long ac = lcm(a, c);
    long abc = lcm(ab, c);

    while(low<high){
        long mid = low + (high-low)/2;
        long count = mid/a + mid/b + mid/c
                     -mid/ab - mid/bc - mid/ac
                     +mid/abc;

         if(count >=n)
          high = mid;
          else 
          low = mid+1;            
    }
    return (int) low;
    }
}