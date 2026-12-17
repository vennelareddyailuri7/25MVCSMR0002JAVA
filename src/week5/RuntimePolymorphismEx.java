package week5;

class appa {
    void laddu() {
        System.out.println("appa won");
    }
}

class someone extends appa {
    void laddu() {
        System.out.println("someone won");
    }

    void jumka() {
        System.out.println("lakme jumka");
    }

}

public class RuntimePolymorphismEx {
    public static void main(String[] args) {
//        appa obj1 = new appa();
        someone obj2 = new someone();

        appa obj = new someone();
        obj.laddu();
        obj2.jumka();
    }
}


/*
 appa obj = new someone();
 refernce      actual onject
 */
