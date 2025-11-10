import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int i, val, flag=0;
        int[] arr = new int[10];
        for (i = 0; i < 10; i++) {
            System.out.println("Enter the value for index " + i + ":");
            Scanner sc = new Scanner(System.in);
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the element to remove:");
        Scanner sc1 = new Scanner(System.in);
        val = sc1.nextInt();
        System.out.println("Orignal array is =");
        for (i = 0; i < 10; i++) {
            System.out.print(arr[i] + " ");
        }
        for (i = 0; i < 10; i++) {
            if (arr[i] == val) {
                flag=1;
                break;
            }
        }
        if(flag==0){
            System.out.println("\nElement not found in the array.");
        } else {
            for (; i < 9; i++) {
                arr[i] = arr[i + 1];
            }
            System.out.println("\nArray after removing the element:");
            for (i = 0; i < 10; i++) {
                System.out.print(arr[i] + " ");
            }
        }
    }}