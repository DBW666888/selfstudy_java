package day_09;

public class Outer {
    private int a=10;

    /*
    //成员内部类
    class Inner {
        private int a=20;
        public void show() {
            int a=30;
            System.out.println(a);
            System.out.println(this.a);
            System.out.println(Outer.this.a);
        }
    }
     */
    //静态内部类
    static class Inner{
        public void show1(){
            System.out.println("非静态的方法调用！");
        }

        public static void show2(){
            System.out.println("静态的方法调用！");
        }
    }
}
