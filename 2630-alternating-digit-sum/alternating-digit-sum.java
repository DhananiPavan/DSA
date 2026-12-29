class Solution {
    public int alternateDigitSum(int n) {
        int num = n;
        int ans = 0;
        int ans2=0;
        int s = 1;
        int z=-1;
        int i=0;
        while (num != 0) {
            i++;
            // if (num % 10 == 0) {
            //     num /= 10;
            //     continue;
            // }
           
            ans += (num % 10) * s;
            ans2+=(num%10)*z;
            z=z*-1;
            s = s * -1;
            num /= 10;
        }
        if(i%2==0){
            return ans2;
        }
        return ans;
    }
}