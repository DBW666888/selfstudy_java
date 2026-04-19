package day_09;

public class day_09 {
    public static void main(String[] args) {
        /*
        //成员内部类
        Outer.Inner oi=new Outer().new Inner();
        oi.show();


        //静态内部类
        Outer.Inner oi=new Outer.Inner();
        oi.show1();//非静
        Outer.Inner.show2();//静
         */

        //匿名内部类
        new Swim(){
            @Override
            public void swim(){
                System.out.println("重写了游泳的方法！");
            }
        };

        method(
            new Animal(){
            @Override
            public void eat(){
                System.out.println("狗吃骨头！");
            }
        }
        );



    }

    public static void method(Animal a){
        a.eat();
    }
}
