package day_15;

import java.util.ArrayList;
import java.util.Collection;

public class collection {
    public static void main(String[] args) {
        Collection<String> coll=new ArrayList<>();
        coll.add("aaa");
        coll.add("bbb");
        coll.add("ccc");
        coll.add("ddd");

        /*
        //迭代器遍历
        Iterator<String> it=coll.iterator();
        while (it.hasNext()){
            String str=it.next();
            if ("bbb".equals(str)){
                it.remove();
            }

        }
        System.out.println(coll);


        //增强for遍历
        for (String s : coll) {
            System.out.println(s);
        }
         */

        //lambda表达式遍历
//        coll.forEach(new Consumer<String>() {
//            @Override
//            public void accept(String s) {
//                System.out.println(s);
//            }
//        });

        coll.forEach(s-> System.out.println(s));

    }
}
