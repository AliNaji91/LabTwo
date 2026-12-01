import java.lang.classfile.attribute.SourceDebugExtensionAttribute;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Lab2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

//        System.out.println("Question 1");
//        ArrayList<String> arr1 = new ArrayList<>();
//        arr1.add("cat");
//        arr1.add("dog");
//        arr1.add("red");
//        arr1.add("is");
//        arr1.add("am");
//        ArrayList<String> newarr = new ArrayList<>();
//        for (String str : arr1){
//            if (str.length()<3){
//                continue;
//            }else {
//                newarr.add(str);
//            }
//        }
//        System.out.println(newarr);
//
//
//        System.out.println("\nQuestion 2");
//        System.out.println("Enter the number:");
//        int numti = input.nextInt();
//        int[] arr2 = {1,1,1,3,3,5,7};
//        int con2=0;
//        for (int ti = 0;ti<arr2.length;ti++){
//            if(arr2[ti]==numti){
//                con2++;
//            }
//        }
//        System.out.println(numti+" occurs "+con2+" times");
//
//
//
//        System.out.println("\nQuestion 3");
//        int[] arr3={1,4,17,7,25,3,100};
//        System.out.println("Enter number of k:");
//        int k = input.nextInt();
//        System.out.println("The largest "+k+" number is");
//        for (int li=0;li<k;li++){
//            int max = arr3[0];
//            for (int i=0;i< arr3.length;i++){
//                if (arr3[i]>max){
//                    max = arr3[i];
//                }
//            }
//            System.out.print(max+ " ");
//            for (int m=0;m< arr3.length;m++){
//                if (arr3[m]==max){
//                    arr3[m]=-1;
//                    break;
//                }
//            }
//        }
//
//
//        System.out.println("\nQuestion 4");
//        int[] arr4 = {5,4,3,2,1};
//        revarr(arr4);
//        for (int ar4 :arr4){
//            System.out.print(ar4+" ");
//        }


        System.out.println("\nQuestion 5");
        System.out.println("Enter array size;");
        int size = input.nextInt();
        int[] arr5 = new int[size];
        System.out.println("1.Accept elements of an arry" +
                "\n2.Display elements of an array" +
                "\n3.Search the element withen array" +
                "\n4.Sort the array" +
                "\n5.Stop");
        int need;
        do {
            System.out.println("Enter choice:");
            need = input.nextInt();
            switch (need) {
                case 1:
                    for (int c1 = 0; c1 < size; c1++) {
                        System.out.println("Enter number:");
                        arr5[c1] = input.nextInt();
                    }
                    break;
                case 2:
                    for (int c2 = 0; c2 < size; c2++) {
                        System.out.print(arr5[c2] + " ");
                    }
                    System.out.println();
                    break;
                case 3:
                    System.out.println("Enter number you need search:");
                    int sernum = input.nextInt();
                    boolean within = false;
                    for (int w = 0; w < size; w++) {
                        if (arr5[w] == sernum) {
                            within = true;
                        }
                    }
                    if (within) {
                        System.out.println("Number " + sernum + " within");
                    } else {
                        System.out.println("Number " + sernum + " not within");
                    }
                    break;
                case 4:
                    for (int c4 = 0; c4 < size; c4++) {
                        for (int i4 = 0; i4 < size; i4++) {
                            if (arr5[c4] < arr5[i4]) {
                                int tp = arr5[c4];
                                arr5[c4] = arr5[i4];
                                arr5[i4] = tp;
                            }
                        }
                    }
                    System.out.println("Array sorted");
                    break;
                case 5:
                    System.out.println("Thank you.");
                    break;
                default:
                    System.out.println("Wrong choice");
            }
        } while (need != 5);


        System.out.println("\nQuestion 6");
        System.out.print("Enter minimum value: ");
        int min = input.nextInt();

        System.out.print("Enter maximum value: ");
        int max = input.nextInt();

        System.out.print("Enter number of random numbers: ");
        int count = input.nextInt();

        randomNum(min, max, count);

        System.out.println("\nQuestion 7");

        input.nextLine();

        System.out.print("Enter a password: ");
        String pass = input.nextLine();

        int totalScore = 0;

        totalScore = checkLength(pass)
                + checkSpecialCharacters(pass)
                + checkUpperCaseLowerCase(pass);

        if (totalScore >= 8) {
            System.out.println("Password is strong.");
        }
        else if (totalScore >= 5) {
            System.out.println("Password is moderately strong.");
        }
        else {
            System.out.println("Password is weak.");
        }

        System.out.println("\nQuestion 8");

        System.out.print("Enter the number of Fibonacci terms: ");
        int con8 = input.nextInt();

        fibonacci(con8);

    }


    public static void revarr(int[] arr) {
        for (int r = 0; r < arr.length / 2; r++) {
            int tem = arr[r];
            arr[r] = arr[arr.length - 1 - r];
            arr[arr.length - 1 - r] = tem;
        }
    }

    public static void randomNum(int min, int max, int count) {

        Random rand = new Random();

        for (int i = 0; i < count; i++) {

            int num = rand.nextInt(max - min + 1) + min;

            System.out.print(num + " ");
        }


    }

    public static int checkLength(String pass) {

        if (pass.length() >= 8) {
            return 3;
        }
        else if (pass.length() >= 6) {
            return 2;
        }
        else {
            return 0;
        }
    }
    public static int checkSpecialCharacters(String pass) {

        for (int i = 0; i < pass.length(); i++) {

            if (!(pass.charAt(i) >= 'A' && pass.charAt(i) <= 'Z') &&
                    !(pass.charAt(i) >= 'a' && pass.charAt(i) <= 'z') &&
                    !(pass.charAt(i) >= '0' && pass.charAt(i) <= '9')) {

                return 2;
            }
        }

        return 0;
    }
    public static int checkUpperCaseLowerCase(String pass) {

        boolean upper = false;
        boolean lower = false;

        for (int i = 0; i < pass.length(); i++) {

            if (pass.charAt(i) >= 'A' && pass.charAt(i) <= 'Z') {
                upper = true;
            }

            if (pass.charAt(i) >= 'a' && pass.charAt(i) <= 'z') {
                lower = true;
            }
        }

        if (upper && lower) {
            return 3;
        }
        else {
            return 0;
        }
    }
    public static void fibonacci(int count) {

        int a = 0;
        int b = 1;
        int c;

        System.out.println("Fibonacci sequence:");

        for (int i = 0; i < count; i++) {

            System.out.print(a + " ");

            c = a + b;
            a = b;
            b = c;
        }
    }
}
