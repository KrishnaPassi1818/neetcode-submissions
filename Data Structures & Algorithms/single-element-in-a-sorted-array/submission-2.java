class Solution {
    public int singleNonDuplicate(int[] a) {
        if (a.length==1 || a[0]!=a[1]) return a[0];
        if (a[a.length-1]!=a[a.length-2]) return a[a.length-1];
        int result=-1;
        int low=0; int high=a.length-1;
        while (low<=high) {
            int mid=low+(high-low)/2;
            if (a[mid]!=a[mid+1]&&a[mid]!=a[mid-1]) return a[mid];

            int firstOcc=mid;
            int secondOcc=mid;
            if (a[mid-1]==a[mid]) firstOcc=mid-1;
            else secondOcc=mid+1;

            int leftCount=firstOcc-low;
            int rightCount=high-secondOcc;

            if (leftCount%2==0) low=secondOcc+1;
            else high=firstOcc-1;
        }
        return -1;
    }
}