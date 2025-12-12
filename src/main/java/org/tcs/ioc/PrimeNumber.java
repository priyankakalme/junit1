package org.tcs.ioc;

public class PrimeNumber {

    public boolean isPrime(int num) {

        for (int i = 2; i <= num / 2; i++) {
            if (num % i == 0) {
                return false;
            }


        }
        return true;
    }

}