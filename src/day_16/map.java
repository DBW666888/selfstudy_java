package day_16;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class map {
    public static void main(String[] args) {
        Map<String,String> m=new HashMap<>();
        m.put("郭靖","黄蓉");
        m.put("韦小宝","双儿");
        m.put("杨过","小龙女");

        //System.out.println(m);
        //一：用键找值
        Set<String> keys=m.keySet();
        for (String key : keys) {
            String value=m.get(key);
            System.out.println(key + " = " +value);
        }

        System.out.println("==================");

        //二：键值对
        m.forEach((key, value)-> System.out.println(key + " = " +value));
    }
}
