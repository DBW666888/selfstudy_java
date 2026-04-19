package day_08;

public class AnimalTest {
    public static void main(String[] args) {
        Animal a = new Dog();
        System.out.println(a.name);
        a.eat();

        if (a instanceof Dog d){
            d.lookHome();
        }
        else  if (a instanceof Cat c){
            c.catchMouse();
        }
        else
        {
            System.out.println("没有这个动物！");
        }

    }
}

class Animal{
    String name="动物";
    public void eat(){
        System.out.println("动物在吃东西！");
    }
}

class Dog extends Animal{
    String name="狗";
    @Override
    public void eat(){
        System.out.println("狗在吃骨头！");
    }

    public void lookHome(){
        System.out.println("狗在看家！");
    }
}

class Cat extends Animal{
    String name="猫";
    @Override
    public void eat(){
        System.out.println("猫在吃鱼干！");
    }

    public void catchMouse(){
        System.out.println("猫在抓老鼠！");
    }
}


