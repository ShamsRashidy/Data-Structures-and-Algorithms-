import java.util.Scanner;

public class RemoveItenFromArray {
    public static void main(String[] args) {
         
        int i, key, index = 10;
        int arr[] = new int[10];
        Scanner sc = new Scanner(System.in);
        for (i = 0; i < arr.length; i++) {
            System.out.println("Please Enter  value for index NO: "+ i);
            arr[i]=sc.nextInt();
        }
        //////////
        System.out.println("Array Befor removing");
        for (i = 0; i < arr.length; i++) {
        System.out.println(arr[i]);
        }
        System.out.println("Please Enter element to be remove:: \n");
        key=sc.nextInt();
        for (i = 0; i < index; i++) {
            if (arr[i]==key) {
                for (int j = i; j < index; j++) {
                    arr[j] = arr[j+1];
                    index--;
                    i--;
                }
            }

        }
        System.out.println("Array After removing");
        for (i = 0; i < arr.length; i++) {
        System.out.println(arr[i]);
        }

    }
}
