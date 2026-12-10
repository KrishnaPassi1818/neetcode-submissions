class Solution {
    public int[] getConcatenation(int[] a) {
        int[] result = new int[a.length*2];
        for(int i=0; i<a.length; i++) {
            result[i] = a[i];
        }
        for(int i=0; i<a.length; i++) {
            result[i+a.length] = a[i];
        }
        return result;
    }
}