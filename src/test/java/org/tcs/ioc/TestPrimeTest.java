package org.tcs.ioc;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class TestPrimeTest {
private  PrimeNumber pm=new PrimeNumber();

    @ParameterizedTest(name="{index} - {0} is Prime")
    @ValueSource(ints = {2,5,6,7,8,9} )
    void isPrime(int num) {

            boolean actual = pm.isPrime(num);
            assertTrue(actual);
        }

    }
