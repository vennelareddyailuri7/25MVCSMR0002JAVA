package strintut;

public class stringEx {
    public static void main(String[] args) {
        String s="Vennela";
//        s=s.concat(" Reddy");
//        System.out.println(s);
        String a="Vennela";
//        System.out.println(s.equals(a));
        System.out.println(s==a);
        String b="night";
        b=b.concat("rides");
        System.out.println(b);
    }
}

/*
string is immutable ,it creates new object
2 ways to create object
1) string literal
2)new keyword
==checks address reference
.equals checks content value
 */
