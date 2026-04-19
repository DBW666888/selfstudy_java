package day_08;

public class Test2 {
    public static void main(String[] args) {
        Manager m = new Manager("001","zhangsan",15000,8000);
        System.out.println(m.getId()+","+m.getName()+","+m.getSalary()+","+m.getBouns());
        m.work();
        m.eat();


        Cook c = new Cook("001","lisi",10000);
        System.out.println(c.getId()+","+c.getName()+","+c.getSalary());
        c.work();
        c.eat();

    }
}
