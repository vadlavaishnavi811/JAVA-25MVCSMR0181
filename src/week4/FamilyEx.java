package week4;
class Grandmother{
    void chubby(){
        System.out.println("chubbiness");
    }
}
class mother extends Grandmother{


}
class vicky extends mother{
    void chubby(){
        System.out.println("Morechubbiness");
    }

}
public class FamilyEx {
    public static void main(String[] args) {
        vicky obj = new vicky();
        obj.chubby();

    }
}

