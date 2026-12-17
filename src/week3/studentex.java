package week3;

class student {
    int id;
    String name;

    public student() {
    }

    public student(int id, String name) {
        this.id = id;
        this.name = name;
    }


    void display() {
        System.out.println(id);
        System.out.println(name);

    }
}

public class studentex {
    public static void main(String[] args) {
        student obj = new student();
        student obj1 = new student(1,"vaishu");

        obj.display();
        obj1.display();
    }
}
