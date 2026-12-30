package week6;
abstract class Meghana{
    abstract void engine();
}
class lohitha extends Meghana{

    @Override
    void engine() {
        System.out.println("i know how engine works");
    }
}

public class AbstractionEx {
    public static void main(String[] args) {
        Meghana obj=new lohitha();
        obj.engine();
    }
}




/*
Abstraction - 2 types
abstract class
interface

hiding implemntation,showing only essential parts

Note:
if there is 1 abstract class or 1 interface
there should be atleast 1 class which implements it



=======================================
abstract class
can have instance variables
contain constructor
supports only single inheritance
uses extends keyword
can have abstract or concrete methods
instance & static variable
cannot create object


=============================================
interface

only public static final variable
no construtor
supports multiple inheritance
uses implements keyword
can have abstract & private,default,static methods
constants only
cannot create object
 */