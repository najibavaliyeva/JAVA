import java.util.Arrays;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
//        //Task 1. 10 olculu array yarat
        int[] arr = {14, 23, 38, 4, 50, 62, 77, 89, 90, 10};
//        for (int i = 0; i < arr.length; i++) {
//            // System.out.println(Arrays.toString(arr));
//            System.out.print(arr[i] + " ");
//            System.out.println("\n");
//        }
//
//        //Task2 arrayin butun elementleri  cemi ve ededi ortasin tap
//        int sum = 0;
//        for (int i = 0; i < arr.length; i++) {
//            sum += arr[i];
//        }
//        int average = (int) sum / arr.length;
//        System.out.println("sum: " + sum);
//        System.out.println("average: " + average);
//        System.out.println("\n");
//
//
//        //Task3 cut ve tek elementlerin sayi
//        int even = 0;
//        int odd = 0;
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] % 2 == 0) {
//                even++;
//            } else {
//                odd++;
//            }
//        }
//        ;
//        System.out.println("cut " + even);
//        System.out.println("tek " + odd);
//        System.out.println("\n");
//
//
//        //Task4 en  boyuk ve kicik elementi tap
//        int max = 0;
//        int min = 0;
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] > max) max = arr[i];
//            if (arr[i] < min) min = arr[i];
//        }
//        System.out.println("max " + max);
//        System.out.println("min " + min);
//        System.out.println("\n");
//
//        //Task5 sondan evvele dogru cap et
//        for (int i = arr.length - 1; i >= 0; i--) {
//            System.out.print(arr[i] + " ");
//        }
//        System.out.println("\n");
//
//        //Task6 istifadeci 1 eded daxil edir bu array-dirse index-i yoxdursa "not found " qaytar
//        Scanner sc = new Scanner(System.in);
//        System.out.print("enter digit:  ");
//        int number = sc.nextInt();
//        int index = -1;
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] == number) {
//                index = i;
//                break;
//            }
//        }
//        ;
//        if (index != -1) {
//            System.out.println("index: " + index);
//        } else {
//            System.out.println("not found");
//        }
//        System.out.println("\n");

        //Tasks
        //1. verilmis arrayi ascending (artan) ve  descending (azalan) qaydada sirala
//       azdan coxa ascending
        for (int i = 0; i <arr.length ; i++) {
            for (int j = i+1; j <arr.length ; j++) {
             if(arr[i] > arr[j]){
                 int temp = arr[i];
                 arr[i]= arr[j];
                 arr[j]=temp;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
        System.out.println("\n");
        //coxdan aza
        for (int i = 0; i <arr.length ; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if(arr[i]<arr[j]){
                    int temp =arr[i];
                    arr[i] = arr[j];
                    arr[j]= temp;
                }
            }
        }  System.out.println(Arrays.toString(arr));
        System.out.println("\n");

        //2.indeksdeki elementlerin yerini deyisdirilmesi(swp) istifadeciden iki indeks al
        //ve hemin indekslerin qiymetini deyis
        //Task2 swap
        Scanner scanner = new Scanner(System.in);
        System.out.print("first index: ");
        int i1 = scanner.nextInt();
        System.out.print(" second index: ");
        int i2 = scanner.nextInt();

        if (i1 >= 0 && i1 < arr.length && i2 >= 0 && i2 < arr.length) {
            int box = arr[i1];
            arr[i1] = arr[i2];
            arr[i2] = box;
            System.out.println("Swap-dan sonra: " + Arrays.toString(arr));
        } else {
            System.out.println("Index false");// (0-" + (arr.length - 1) + " olmalidir)");
        }

        //3.Array_da yalniz cut ededleri saxla , tekleri sil getsin
        int evenCount = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0)
                evenCount++;
        }

        int evenArr[] = new int[evenCount];
        int n = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                evenArr[n] = arr[i];
                n++;
            }
        }
        System.out.println("cutler: " + Arrays.toString(evenArr));
    }
}