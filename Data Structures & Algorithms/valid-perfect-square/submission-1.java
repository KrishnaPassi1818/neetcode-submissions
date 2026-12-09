class Solution {
    public boolean isPerfectSquare(int x) {
        int st=0;
        int end=x;
        boolean ans=true;
        while(st<=end) {
            int mid=st+(end-st)/2;
            if((long)mid*mid==x) return true;
            else if((long)mid*mid>x) end=mid-1;
            else st=mid+1;
        }
        return false;
    }
}