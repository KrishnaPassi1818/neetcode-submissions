class Solution {
    public int[] getConcatenation(int[] n) {
        int[] a = new int[2*n.length];
        int i=0;
        for (int j = 0; j < n.length; j++) {
            a[j]=n[j];
        }
        for (int j = n.length; j < a.length; j++) {
            a[j] = a[i++];
        }
        return a;
    }
}