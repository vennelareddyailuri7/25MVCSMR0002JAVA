package week7;

interface payment{
    void pay();
}
class UPI implements payment{

    @Override
    public void pay() {
        System.out.println("UPI payment");
    }
}
class cash implements payment{

    @Override
    public void pay() {
        System.out.println("cash payment");
    }
}
public class interfaceExample2 {
    public static void main(String[] args) {
        payment obj1=new UPI();
        payment obj2=new cash();
        obj1.pay();
        obj2.pay();


    }
}
