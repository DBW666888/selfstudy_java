package day_11;

public class Math_API {
    public static void main(String[] args) {
        /*
        //取绝对值
        System.out.println(Math.abs(-12.34));
        //向上取整
        System.out.println(Math.ceil(12.34));
        //向下取整
        System.out.println(Math.floor(12.34));
        //四舍五入
        System.out.println(Math.round(12.34));
        //取较大值
        System.out.println(Math.max(20,30));
        //取较小值
        System.out.println(Math.min(20,30));
        //a的b次幂
        System.out.println(Math.pow(4,0.5));
        //开平方根
        System.out.println(Math.sqrt(4));
        //开立方根
        System.out.println(Math.cbrt(8));
        //取0-1的随机数
        System.out.println(Math.random());


        System.out.println(ifPrime1(997));
         */

        long start= System.currentTimeMillis();
        for (int i=1;i<=100000;i++)
        {
            Boolean flag=ifPrime2(i);
            if (flag)
            {
                System.out.println(i);
            }
        }
        long end= System.currentTimeMillis();
        System.out.println(end-start);

    }

    //判断是否为质数（方法1）642ms
    public static boolean ifPrime1(int num){
        int count=0;
        for(int i=2;i<num;i++){
            count++;
            if(num%i==0){
                return false;
            }
        }
        System.out.println(count);
        return true;
    }

    //判断是否为质数（方法2）49ms
    public static boolean ifPrime2(int num){
        int count=0;
        for(int i = 2; i< java.lang.Math.sqrt(num); i++){
            count++;
            if(num%i==0){
                return false;
            }
        }
        System.out.println(count);
        return true;
    }
}
