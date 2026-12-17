package week4;
class father{
    void politics(){
        System.out.println("he loves politics");
    }
}
class mother extends father{
    void beauty(){
        System.out.println("she looks beautiful");
    }

}
class sister extends mother{
    void bike(){
        System.out.println("she loves bike nightrides ");
    }

}
class brother extends sister{
    void cricket(){
        System.out.println("he loves playing cricket");
    }

}

public class HierarchicalEx {
    public static void main(String[] args) {
        mother obj= new mother();
        obj.beauty();

        father obj1 = new father();
        obj1.politics();

        brother obj2 = new brother();
        obj2.cricket();

        sister obj3 = new sister();
        obj3.bike();




    }
}
