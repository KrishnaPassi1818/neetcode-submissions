class Solution {
    public void reverseString(char[] s) {
        int p=0;
        int q=s.length-1;
        for (int i = 0; i < s.length/2; i++) {
            char temp = s[p];
            s[p] = s[q];
            s[q] = temp;
            p++;q--;
        }
    }
}