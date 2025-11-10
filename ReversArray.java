public class ReversArray {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5};
        int j = array.length-1, i = 0, temp;
        for (int k = 0; k < array.length; k++) {
            System.out.print("\t " + array[k]);
        }
        while (i <= j) { 
            temp = array[i];
            array[i] = array[j];
        array[j]=temp;
        i++;
        j--;
         }
         System.out.println("");
         for (int k = 0; k < array.length; k++) {
            System.out.print(" \t" + array[k]);
        }
    }

}
