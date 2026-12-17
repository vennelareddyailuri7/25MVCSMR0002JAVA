package week5;
class sherni{
    void eatingGame(){
        System.out.println("sherni won");
    }
}
class sherubhai extends sherni{
    void eatingGame(){
        System.out.println("sherubhai won");
    }

}
class sherubidda extends sherubhai{
    void eatingGame(){
        System.out.println("sherubidda won");
    }

}
public class lionfamilyEx {
    public static void main(String[] args) {
        sherni obj= new sherubidda();
        obj.eatingGame();

    }
}
