import java.util.Arrays;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        //Task 1. 10 olculu array yarat
        int[] arr = {14, 23, 38, 4, 50, 62, 77, 89, 90, 10};
        for (int i = 0; i < arr.length; i++) {
            // System.out.println(Arrays.toString(arr));
            System.out.print(arr[i] + " ");
            System.out.println("\n");
        }

        //Task2 arrayin butun elementleri  cemi ve ededi ortasin tap
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        int average = (int) sum / arr.length;
        System.out.println("sum: " + sum);
        System.out.println("average: " + average);
        System.out.println("\n");


        //Task3 cut ve tek elementlerin sayi
        int even = 0;
        int odd = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }
        ;
        System.out.println("cut " + even);
        System.out.println("tek " + odd);
        System.out.println("\n");


        //Task4 en  boyuk ve kicik elementi tap
        int max = 0;
        int min = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) max = arr[i];
            if (arr[i] < min) min = arr[i];
        }
        System.out.println("max " + max);
        System.out.println("min " + min);
        System.out.println("\n");

        //Task5 sondan evvele dogru cap et
        for (int i = arr.length-1;  i >= 0;i--){
            System.out.print(arr[i] + " ");
        }
        System.out.println("\n");

        //Task6 istifadeci 1 eded daxil edir bu array-dirse index-i yoxdursa "not found " qaytar
        Scanner sc= new Scanner(System.in);
        System.out.print("enter digit:  ");
        int number = sc.nextInt();
          int index = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == number) {
                index = i;
                break;
            }
        };
        if (index != -1) {
            System.out.println("index: " + index);
        } else {
            System.out.println("not found");
        }

    }
}