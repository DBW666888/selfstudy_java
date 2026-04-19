package day_13;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class question {
    public static void main(String[] args) throws ParseException {
        String birthday="2002-12-28";
        SimpleDateFormat sdf=new SimpleDateFormat("yyyy年MM月dd日");
        Date date=sdf.parse(birthday);
        long birthdayTime=date.getTime();
        long todayTime=System.currentTimeMillis();
        long time=todayTime-birthdayTime;
        System.out.println(time/1000/60/60/24);
    }
}
