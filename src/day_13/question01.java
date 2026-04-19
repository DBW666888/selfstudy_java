package day_13;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public class question01 {
    public static void main(String[] args) throws ParseException {
        /*
        String str="123456";
        if (!str.matches("[1-9]\\d{0,9}")) {
            System.out.println("输出格式有误！");
        }
        else {
            System.out.println("输出格式正确！");
            int num=0;
            for (int i=0;i<str.length();i++){
                int data=str.charAt(i)-'0';
                num=num*10+data;
            }
            System.out.println(num+1);
        }
         */

        String birthday="2002年12月28日";
        SimpleDateFormat sdf=new SimpleDateFormat("yyyy年MM月dd日");
        Date date=sdf.parse(birthday);
        long birthdayTime=date.getTime();
        long todayTime=System.currentTimeMillis();
        long time=todayTime-birthdayTime;
        System.out.println(time/1000/60/60/24);

        LocalDate ld1=LocalDate.of(2002,12,28);
        LocalDate ld2=LocalDate.now();
        long t=ChronoUnit.DAYS.between(ld1,ld2);
        System.out.println(t);

    }
}
