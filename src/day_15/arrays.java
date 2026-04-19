package day_15;

import java.util.Arrays;
import java.util.Comparator;

public class arrays {
    public static void main(String[] args) {
        Integer[] arr={5,6,4,2,7,1,9,3,8};
        //匿名内部类写法
        Arrays.sort(arr,new Comparator< Integer>(){
            @Override
            public int compare(Integer o1, Integer o2) {
                return o2-o1;
            }
        });
        System.out.println(Arrays.toString(arr));
        //Lambda表达式写法
        Arrays.sort(arr,(o1,o2)->o2-o1);
        System.out.println(Arrays.toString(arr));
    }

}
