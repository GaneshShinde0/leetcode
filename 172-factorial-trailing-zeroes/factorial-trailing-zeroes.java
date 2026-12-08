class Solution {
    public int trailingZeroesNaive6ms(int n) {
        int factors2 = 0;
        int factors10 = 0;
        int factors5=0;
        for(int j=1;j<=n;j++){
            int i=j;
            while(i!=0){
                if(i%10==0){
                    factors10+=1;
                    i/=10;
                    continue;
                }else if(i%2==0){
                    factors2+=1;
                    i/=2;
                    continue;
                }else if(i%5==0){
                    factors5+=1;
                    i/=5;
                    continue;
                }
                break;
            }
        }
        return factors10+Math.min(factors2,factors5);
    }

    public int trailingZeroes(int n) {
        int ans=0;
        ans=n/5+n/25+n/125+n/625+n/3125;
        int rem=n%10;
        // if(rem>=5){
        //     ans=ans+1;
        // }
        return ans;
    }
}