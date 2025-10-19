class LongestSEO {
    public static int maxEvenOdd(int arr[]) {
        int res=1;
        int count=1;
        int n=arr.length;
        for(int i=1;i<n;i++){
            if((arr[i]%2==0 && arr[i-1]%2!=0) || (arr[i]%2!=0 && arr[i-1]%2==0)){
                count++;
                res=Math.max(count, res);
            }else{
                count=1;
            }
        }
        return res;
    }
}