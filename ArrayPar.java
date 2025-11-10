public class ArrayPar {
    public static void main(String[] args) {
        int age[] = new int[10];
        age[0] = 12;
        age[1] = 22;
        age[2] = 33;

        for (int i = 0; i < age.length; i++) {
            System.out.println("Elemrnt : "+ age[i]);
        }
        int max= age[0], min = age[0];
        for (int i = 0; i < age.length; i++) {
            if(max < age[i])
            max = age[i];
        }
        for (int i = 0; i < age.length; i++) {
            if(min > age[i])
            min = age[i];
        }
        System.out.println("Max = " + max);
        System.out.println("Max = " + min);
        age[2] = 99;
        System.out.println("indx no 2" + age[2]);
    }
}
