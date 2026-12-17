package week4;

class student {
    int sid;
    String sname;

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        if (sid > 0) {
            this.sid = sid;
        }
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }
}

public class Encapusultionex {
    public static void main(String[] args) {

        student obj = new student();
        obj.sid = -101;
        obj.sname = "vaishu";

        System.out.println(obj.sid);
        System.out.println(obj.sname);
    }


}











/*
Encapusulation
Binding data & methods together in an single entity
(to protect data through methods)

keep variables private,
access variables through methods
 */