package assignment;

import java.util.Scanner;

public class BostonNumber {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int originalDigitSum = sumOfDigits(n);
        int temp = n;
        int factorDigitSum = 0;

        
        for (int i = 2; i * i <= temp; i++) {
            while (temp % i == 0) {
                factorDigitSum += sumOfDigits(i);
                temp /= i;
            }
        }

        
        if (temp > 1) {
            factorDigitSum += sumOfDigits(temp);
        }

        if (originalDigitSum == factorDigitSum) {
            System.out.println(1);
        } else {
            System.out.println(0);
        }

        sc.close();
    }
    public static int sumOfDigits(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }
}
