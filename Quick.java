public class Quick {
    public static void printArr(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    
    public static void quickSort(int arr[],int si,int ei){
        if(si >= ei){
            return;
        }
        int pidx = partition(arr,si,ei);
        quickSort(arr, si, pidx-1);
        quickSort(arr, pidx+1,ei);
    }

    public static int partition(int arr[],int si,int ei){
        int pivot = arr[ei];
        int i = si-1;
        for(int j=si;j<ei;j++){
            if(arr[j] <= pivot){
             i++;
            int temp = arr[j];
            arr[j] = arr[i];
            arr[i] = temp;   
            }    
        }
        i++;
        int temp = arr[i];
        arr[i] = arr[ei];
        arr[ei] = temp;
        return i;
    }
    public static void main(String[] args) {
        int arr[] = {2,1,6,3,0,8,5,7,9};
        quickSort(arr,0,arr.length-1);
        printArr(arr);
    }
}
