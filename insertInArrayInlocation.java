public class insertInArrayInlocation {
    public static void main(String[] args) {
        int i, val, loc;
        int[] arr = new int[10];
        for (i = 0; i < 9; i++) {
            System.out.println("Enter the value for index " + i + ":");
            java.util.Scanner sc = new java.util.Scanner(System.in);
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the element to insert:");
        java.util.Scanner sc1 = new java.util.Scanner(System.in);
        val = sc1.nextInt();
        System.out.println("Enter the location to insert the element (0-9):");
        loc = sc1.nextInt();
        if (loc < 0 || loc > 9) {
            System.out.println("Invalid location. Please enter a location between 0 and 9.");
            return;
        }
        for (i = 8; i >= loc; i--) {
            arr[i + 1] = arr[i];
        }
        arr[loc] = val;
        System.out.println("Array after inserting the element:");
        for (i = 0; i < 10; i++) {
            System.out.print(arr[i] + " ");
        }
    }
    
}
