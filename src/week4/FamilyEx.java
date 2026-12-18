package week4;

class GrandMother{
    void chubby(){
        System.out.println("chubbiness");
    }
}

class Mother extends GrandMother{

}

class Vennela extends Mother{
    void chubby(){
        System.out.println("more chubbiness");
    }

}
public class FamilyEx {
    static void main() {
        Vennela obj = new Vennela();
        obj.chubby();
    }
}







