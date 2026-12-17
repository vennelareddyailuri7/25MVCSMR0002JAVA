package week4;
class KrishnaReddy{
     int asset(){
         return 100000;
     }
}
class Priyatham extends KrishnaReddy{
    int asset(){
        return 60000;
    }

}

public class AssertEx {
    public static void main(String[] args) {
         KrishnaReddy obj=new KrishnaReddy();
        System.out.println(obj.asset());

        Priyatham obj1 = new Priyatham();
        System.out.println(obj1.asset());

    }
}
