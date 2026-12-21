import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        //Methods task:
        int number1 = 23;
        int number2 = 45;
        System.out.println("Sum = " + Add(number1, number2));
        System.out.println("isEven = " + isEven(9));
        System.out.println("Max = " + Max(63, 45, 12));
        System.out.println("Loop = " + factorial(6));
        System.out.println("Rekursiya = " + factorialRec(6));
        int arr[]= {8,34,76,87,98,122,122};
        System.out.println("secondMax = " +  secondMax(arr));
        System.out.println("Unique = " + Arrays.toString(removeDubl(arr)));
    }

    //  iki ededin ceminin Add methodu
    static int Add(int number1, int number2) {
        return number1 + number2;
    }

    //cut olub-olmadigini yoxlayan boolean methodu
    static boolean isEven(int n) {
        if (n % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }

    //3 ededden en boyuyunu qaytarin
    static int Max(int a, int b, int c) {
        int max = a;
        if (b > max) {
            max = b;
        }
        if (c > b) {
            max = c;
        }
        return max;
    }//Necibe unutma a en boyukdur b ondan boyukdurse b max olur eger c boyukdurse max o olur
   //Faktorial: n ədədinin faktorialını qaytaran factorial(n) metodunu əvvəl dövrlə,
   // sonra rekursiya ilə yazın.
     static long factorial(int n){
        long result =1;
         for (int i = 1; i <= n; i++) {
             result = result * i;
         } return result;
     }

    //rekursa ile
    static  long factorialRec(int n){
        if(n<=1){
            return 1;
        }
        return n * factorialRec(n-1);
    }

    //Array:array-i siralamadan 2ci en boyuk elementi tap
      static int secondMax(int[] arr){
        int max = Integer.MIN_VALUE;
        int  second = Integer.MIN_VALUE;
          for (int i = 0; i <arr.length ; i++) {
              if(arr[i] > max){
                  second =max;
                  max = arr[i];
              } else if (arr[i] > second && arr[i] !=max) {
                second = arr[i];
              }
          }return  second;
      }
    //siralanmis array-dan tekrarlananlari sil ve unikallari qaytar
    static int[] removeDubl(int[] arr){
        if(arr.length == 0){
            return arr;
        }
        //unikallar say
        int count =1 ;
        for (int i = 1; i < arr.length ; i++) {
            if (arr[i] != arr[i - 1]) {
                count++;
            }
        }
        //unikal say=doldur
            int[] result = new int[count];
            result[0] = arr[0];
            int index = 1;
            for (int i  = 1; i < arr.length; i++) {
                if (arr[i] != arr[i - 1]) {
                    result[index] = arr[i];
                    index++;
                }
            }
            return result;
    }
       


}



