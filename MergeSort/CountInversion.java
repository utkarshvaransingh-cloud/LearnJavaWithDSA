public class CountInversion {

    /*
        2,4,2,3,1
        (2,1)
        (4,2),(4,3),(4,1)
        (2,1)
        (3,1)

    */

    static int cnt;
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


    // optimise...
    public static int inversionCount(int[] arr){
        cnt=0;
        mergeSort(arr);
        return cnt;
    }
    public static void mergeSort(int[] arr){
        int n=arr.length;
        if(n==1) return ; // return int arr[i / j ]
        int[] a=new int[n/2];
        int[] b=new int[n-n/2];
        int idx=0;
        for(int i=0;i<a.length;i++){
            a[i]=arr[idx++];
        }
        for(int i=0;i<b.length;i++){
            b[i]=arr[idx++];
        }
        mergeSort(a);
        mergeSort(b);
        merge(a,b,arr);   
    }
    public static void merge(int[]a, int[]b, int[]arr){
        int i=0, j=0, k=0;
        while (i<a.length && j<b.length) {
            if(a[i]<=b[j]) arr[k++]=a[i++];
            else{ // a[i]>b[j]
                cnt+=(a.length-i);
                arr[k++]=b[j++];
            }
        }
        while(i<a.length) arr[k++]=a[i++];
        while(j<b.length) arr[k++]=b[j++];
    }
}
