class Solution {
    public void rotate(int[] n, int k) {
        k%=n.length;
        int len=n.length-1;
        reverse(n,0,len);
        reverse(n,0,k-1);
        reverse(n,k,len);
    }
    public static void reverse(int[] n, int i, int j) {
        while (i<j) {
            int temp = n[i];
            n[i] = n[j];
            n[j] = temp;
            i++;
            j--;
        }
    }
}