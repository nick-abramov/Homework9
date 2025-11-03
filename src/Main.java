import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println(" Задача 1 ");

        int [] inputArray1 = {50000, 45000, 80000, 65000, 90000};
        int sum1 = 0;
        int min1 = inputArray1 [0];
        int max1 = inputArray1 [0];

        for (int money1 : inputArray1) {
            sum1 = sum1 + money1;
        }

        for (int money1 : inputArray1) {
            if ( min1 > money1) {
                min1 = money1;
            }
        }

        for (int money1 : inputArray1) {
            if ( max1 < money1) {
                max1 = money1;
            }
        }

        double average = sum1 / inputArray1.length;

        double [] outputArray1 = {sum1, min1, max1, average};
        System.out.println(Arrays.toString(inputArray1));
        System.out.println(Arrays.toString(outputArray1));

        System.out.println(" Задача 2 ");

        int [] inputArray2 = {60000, 55000, 65000, 70000, 50000};
        double [] outputArray2 = new double[5];
        int i = 0;
        for (double tax : inputArray2) {
            tax = tax * 0.13;
            outputArray2 [i] = tax;
            i++;

        }
        System.out.println(Arrays.toString(inputArray2));
        System.out.println(Arrays.toString(outputArray2));


        System.out.println(" Задача 3 ");

        int [] inputArray3 = {10000, 5000, 2000, 0, 8000};
        boolean [] outputArray3 = new boolean[5];
        int index = 0;
        for (int prize : inputArray3) {

            if ( prize > 5000 ) {
                outputArray3[index] = true;
            }
            else {
                outputArray3 [index] = false;
            }
            index++;
        }
        System.out.println(Arrays.toString(inputArray3));
        System.out.println(Arrays.toString(outputArray3));


        System.out.println(" Задача 4 ");

        int [] inputArray4 = {46, 67, -54, 0, 47};
        boolean [] outputArray4 = new boolean[1];
        for ( int balance : inputArray4) {
            if (balance >= 0) {
                outputArray4 [0] = true;
            } else {
                outputArray4 [0] = false;
                break;
            }
        }
        System.out.println(Arrays.toString(inputArray4));
        System.out.println(Arrays.toString(outputArray4));



        System.out.println(" Задача 5 ");
        int [] inputArray5 ={404, 577537, 0, -3453, 70707};
        int [] outputArray5 = new int[1];
        for (int sum : inputArray5){
            if (sum > 0){
                outputArray5[0]++;
            }
        }
        System.out.println(Arrays.toString(inputArray5));
        System.out.println(Arrays.toString(outputArray5));







    }
}