public class CountInversion {
    public static void main(String[] args) {
        int arr[]={2,4,2,3,1};
        System.out.println(inversionCount(arr)); 
    }

    // // Brute force
    // public static int inversionCount(int[] arr){
    //     int cnt=0;
    //     for(int i=0;i<arr.length;i++){
    //         for(int j=i+1;j<arr.length;j++){
    //             if(arr[i]>arr[j]) cnt++;
    //         }
    //     }
    //     return cnt;
    // }

    

}
