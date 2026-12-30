package week6;

abstract class salaar{
    abstract void boxoffice();
}

class prabhas extends salaar{

    @Override
    void boxoffice() {
        System.out.println("most watched movie and almost half of the people's favorite movie☠️💀" +
                "☠️☠️☠️☠️☠️☠️");
    }
}

public class CinemaEx {
    public static void main(String[] args) {
        salaar obj= new prabhas();
        obj.boxoffice();

    }
}
