package week7;
interface flyable{
    void fly();
}
class robo implements flyable{

    @Override
    public void fly() {
        System.out.println("robo can fly");
    }
}
class pakshi implements flyable{

    @Override
    public void fly() {
        System.out.println("pakshi can fly");
    }
}
public class interfaceExample {
    public static void main(String[] args) {
        flyable obj1=new robo();
        flyable obj2=new pakshi();
        obj1.fly();
        obj2.fly();
    }
}
