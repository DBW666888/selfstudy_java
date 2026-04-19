package Abstract_Interface;

public class Test {
    public static void main(String[] args) {
        Frog f = new Frog("青蛙",2);
        System.out.println(f.getName()+","+f.getAge());
        //f.drink();
        f.eat();
        f.swim();

        Sheep s = new Sheep("羊",2);
        System.out.println(s.getName()+","+s.getAge());
        //f.drink();
        s.eat();
        //s.swim();

    }
}
