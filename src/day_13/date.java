package day_13;

import java.text.ParseException;
import java.util.Scanner;

public class date {
    public static void main(String[] args) throws ParseException {
        /*
        Date d1=new Date();
        Long time=d1.getTime();
        time=time+1000L*60*60*24*365;
        d1.setTime(time);
        System.out.println(d1);


        SimpleDateFormat sdf1=new SimpleDateFormat();
        Date d1=new Date(0L);
        String str1=sdf1.format(d1);
        System.out.println(str1);


        String str="2000-11-11";
        SimpleDateFormat sdf1=new SimpleDateFormat("yyyy-MM-dd");
        Date date=sdf1.parse(str);
        SimpleDateFormat sdf2=new SimpleDateFormat("yyyy年MM月dd日");
        String str2=sdf2.format(date);
        System.out.println(str2);


        LocalDate ld= LocalDate.now();
        System.out.println(ld);
         */

        Scanner sc=new Scanner(System.in);
        String str=sc.next();
        System.out.println(str);
    }
}
