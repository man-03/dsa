class Solution {
    public boolean isPalindrome(int x) {
        int y=0, z=0;
        int a=x;
        if (x < 0 || (x % 10 == 0 && x != 0)) return false;
        while(x>0) {
            y=x%10;
            z=z*10+y;
            x/=10;
        }
        if(z==a) return true; else return false;
    }
}
