package day_15;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class list {
    public static void main(String[] args) {
        List<String> list=new ArrayList<>();
        list.add("aaa");
        list.add("bbb");
        list.add("ccc");

//        list.add(1,"ddd");
//
//        String remove=list.remove(0);
//        System.out.println(remove);
//
//        System.out.println(list);

        //前三种遍历+后两种遍历
        //普通for遍历
//        for (int i = 0; i < list.size(); i++) {
//            String str=list.get(i);
//            System.out.println(str);
//        }

        //列表迭代法
        ListIterator<String> it=list.listIterator();
        while (it.hasNext()){
            String str=it.next();
            if (str.equals("bbb")){
                it.add("qqq");
            }
        }
        System.out.println(list);

    }
}
