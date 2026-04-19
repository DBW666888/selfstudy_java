package day_12;

import java.math.BigInteger;
import java.util.Random;

public class BigInteger_API {
    public static void main(String[] args) {
        //2的a次幂减1
        Random r = new Random();
        BigInteger bi = new BigInteger(10, r);
        System.out.println(bi);

        //指定的大整数
        BigInteger bi2 = new BigInteger("123456789");
        System.out.println(bi2);

        //指定进制
        BigInteger bi3 = new BigInteger("100",2);
        System.out.println(bi3);
    }
}
