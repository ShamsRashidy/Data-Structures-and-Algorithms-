public class ArrayRevers {
    public static void main(String[] args) {
        int temp;
        int[] arr = {1, 2, 3, 4, 5};
        for (int i = 0; i < 5; i++) {
                System.out.print(arr[i] + " ");
            }
            int i=0,j=4;
        while (i<=j){
            temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++; 
            j--;  
        }
        System.out.println("Array after reversing:");
        for (int k = 0; k < 5; k++) {
            System.out.print(arr[k] + " ");
         
        }}}
