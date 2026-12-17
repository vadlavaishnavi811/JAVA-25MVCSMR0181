package week5;

class vaishuDad {
    void laddu() {
        System.out.println("vaishuDad won");
    }

    public void j() {

    }
}

class vaishu extends vaishuDad {
    void laddu() {
        System.out.println("vaishu won");

    }
    void jumka(){
        System.out.println("jumkaaaa");
    }
}

public class RuntimepolymophismEx {

    public static void main(String[] args) {

//        vaishuDad obj2 = new vaishuDad();
//        vaishu obj2 = new vaishu();

        vaishuDad obj = new vaishu();
        vaishu obj3 =new vaishu();
        obj.laddu();
        obj3.jumka();
    }
}
/*
  vaishuDad obj = new vaishu();
  reference        actual object
 */