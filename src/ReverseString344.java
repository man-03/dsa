//Time is O(n), not O(log n). The loop runs n/2 times, so when n doubles, the swaps double. That’s linear.
// time O(n) spaceO(1)
class Solution {
    public void reverseString(char[] s) {
        for (int i=0, j=s.length-1; i<s.length/2; i++, j--) {
            char temp=s[i];
            s[i] = s[j];
            s[j]=temp;
        }
    }
}