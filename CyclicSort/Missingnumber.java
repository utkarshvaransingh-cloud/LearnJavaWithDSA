public class Missingnumber {
    public static void main(String[] args) {
        int[] arr={5,3,1,2,6};
        System.out.println(Missingnumber(arr));
    }   
    public static int Missingnumber(int[] arr){ // 5 3 1 2 6
        int i=0;
        int n=arr.length+1; // 1 to n.. 
        while(i<arr.length){
            if(arr[i]==i+1 || arr[i]==n) i++;
            else{
                int idx=arr[i]-1; 
                swap(arr,i,idx);
            } 
        }
        for(i=0; i<arr.length; i++){
            if(arr[i] != i+1) return i+1;
        }
        return n; 
    } 
    public static void swap(int[]arr,int i,int idx){
        int tmp=arr[i];
        arr[i]=arr[idx];
        arr[idx]=tmp;
    }
}
