package week5;

class ArthiDad{

    void laddu(){
        System.out.println("ArthiDad Won");
    }
}

class Arthi extends ArthiDad{
    void laddu(){
        System.out.println("Arthi Won");
    }
    void jumka(){
        System.out.println("lakme jumka");
    }

}
public class RuntimePolymorphism {
    static void main() {
//        ArthiDad obj1 = new ArthiDad();
//        Arthi obj2 = new Arthi();
        Arthi obj = new Arthi();
        obj.laddu();
        Arthi obj3 = new Arthi();
        obj3.jumka();
    }
}
/*
VireenDad obj = new Vireen();
reference        actual object
 */