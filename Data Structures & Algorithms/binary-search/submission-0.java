class Solution {
    public int search(int[] a, int k) {
        int beg=0;
        int end=a.length-1;
        while(beg<=end) {
            if(a[beg+(end-beg)/2]==k) return beg+(end-beg)/2;
            else if(a[beg+(end-beg)/2]>k) end=beg+(end-beg)/2-1;
            else beg=beg+(end-beg)/2+1;
        }
        return -1;
    }
}
