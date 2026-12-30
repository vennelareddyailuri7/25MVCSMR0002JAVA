
package week6;

abstract class katterammakodukulu {
    abstract void sixhiters();
}

class abhishek extends katterammakodukulu {
    void sixhiters() {
        System.out.println("uppal lo kodithe thuppalo padithadhi");
    }
}

public class CricketEx {
    public static void main(String[] args) {
        katterammakodukulu obj = new abhishek();
        obj.sixhiters();
    }
}
