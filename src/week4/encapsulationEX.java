package week4;

class Student1{
    int Sid;
    String Sname;

    public int getSid() {
        return Sid;
    }

    public void setSid(int sid) {
        if(sid>0) {
            this.Sid = Sid;
        }
    }

    public String getSname() {
        return Sname;
    }

    public void setSname(String Sname) {
        this.Sname = Sname;
    }
}

public class encapsulationEX {
    public static void main(String[] args) {
        Student1 obj= new Student1();
        obj.Sname= "vandy";
        obj.setSid(-101);

        System.out.println(obj.Sid);
    }
}
/*
Encapsulation
`````````````
Binding data & methods together in an single entity
(to protect data through methods)


keep variables private,
access varibales through methods(which are public)
 */