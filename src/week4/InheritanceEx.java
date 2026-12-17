package week4;
class Krishna{

    int height(){
        return 6;
    }

}
class Vennela extends Krishna{

    int height(){
        return 7;
    }

}

public class InheritanceEx {
    public static void main(String[] args) {

        Vennela obj = new Vennela();
        System.out.println(obj.height());

    }
}


/*
inheritance
acquiring properties & methods from 1 class to another class

total 5
single
multi  level
hierarchical

java does not support multiple and hybrid
 */
