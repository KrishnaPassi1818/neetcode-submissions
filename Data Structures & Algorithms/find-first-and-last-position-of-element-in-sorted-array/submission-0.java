class Solution {
    public int[] searchRange(int[] a, int key) {
        int[] result={-1,-1};
        int firstOcc=-1;
        int lastOcc=-1;
        int i=0; int j=a.length-1;
        while(i<=j) {
            int mid=i+(j-i)/2;
            if(a[mid]==key) {
                firstOcc = mid;
                j=mid-1;
            } else if (a[mid]>key) j=mid-1;
            else i=mid+1;
        }
        i=0; j=a.length-1;
        while(i<=j) {
            int mid=i+(j-i)/2;
            if(a[mid]==key) {
                lastOcc = mid;
                i=mid+1;
            } else if (a[mid]>key) j=mid-1;
            else i=mid+1;
        }
        result[0]=firstOcc;
        result[1]=lastOcc;
        return result;
    }
}