package day_12;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class regex01 {
    public static void main(String[] args) {
        String qq = "12345678q90";
        System.out.println(checkQQ(qq));
        System.out.println(qq.matches("[1-9]\\d{5,19}"));


        String str="java自从95年问世以来，经历了很多版本。目前企业中用的最多的是java8和Java11，因为这两个是长期支持版本，" +
                "下一个长期支持版本是Java17，相信在未来不久Java17也会逐渐登上历史舞台";
        Pattern p= Pattern.compile("(?i)java([1-9]{1,2})");
        Matcher m=p.matcher(str);
        while (m.find())
        {
            String s=m.group();
            System.out.println(s);
        }


    }

    public static boolean checkQQ(String qq) {
        int len=qq.length();
        if(len<6 || len>20){
            return false;
        }

        if (qq.charAt(0)=='0')
            return false;

        for (int i=0;i<len;i++){
            char c=qq.charAt(i);
            if(!(c>='0' && c<='9'))
                return false;
        }
        return true;
    }
}
