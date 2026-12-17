package week4;

class Vaishudad{
    int height(){
        return 490;
    }

}
class Vaishu extends Vaishudad{
    int height(){
        return 4;
    }

}
public class inheritanceEx {
    public static void main(String[] args) {
         Vaishu obj =new Vaishu();
         System.out.println(obj.height());
    }
}
/*
Inheritance
acquiring properties & methods from 1 class to another class

total 5

single
Hierarchial
multi level


java doesnt support multiple & hubrid

 */
