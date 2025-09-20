public class Lowerbound {
    public static void main(String[] args){
        int[] arr={10,20,30,30,40,50,60,70};
        int lo=0;
        int lb=8;
        int hi=arr.length-1;
        int x=30;
        while (lo<=hi) {
            int mid=lo+(hi-lo)/2;
            if(arr[mid]>=x){
                lb=Math.min(mid, lb);
                hi=mid-1;}
            else{
                lo=mid+1;
            } 
        }
        System.out.println(lb);
    }
}
