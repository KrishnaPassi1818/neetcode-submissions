class Solution {
    public void rotate(int[] n, int k) {
        k%=n.length;
        int i = 0;
        int j = n.length - 1;
        while (i < j) {
            int temp = n[i];
            n[i] = n[j];
            n[j] = temp;
            i++;
            j--;
        }
        i = 0;
        j = k-1;
        while (i < j) {
            int temp = n[i];
            n[i] = n[j];
            n[j] = temp;
            i++;
            j--;
        }
        i = k;
        j = n.length - 1;
        while (i < j) {
            int temp = n[i];
            n[i] = n[j];
            n[j] = temp;
            i++;
            j--;
        }
    }
}