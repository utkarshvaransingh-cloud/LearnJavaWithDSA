public class DuplicateNumber {
    public static void main(String[] args) {
        int[] arr={5,2,4,6,1,4,3};
        System.out.println(findDuplicate(arr));
    }
    public static int findDuplicate(int[] arr){
        
        int i=0;
        int n=arr.length+1;
        while(i<arr.length){
            if(arr[i]==i+1 ) i++; // 1 to n 
            else{
                int idx=arr[i]-1;
                if(arr[i] == arr[idx]) return arr[i];
                // swap
                swap(arr, i, idx);
            } 
        }  
        return -1;
    }
    public static void swap(int[]arr, int i,int idx){
        
        int tmp=arr[i];
        arr[i]=arr[idx];
        arr[idx]=tmp;

    }
}
