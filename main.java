class animal{
    void sound(){
        System.out.println("animal makes sound");
    }
}
class dog extends animal{
    void sound(){
        System.out.println("dogs barks");
    }
}
public class main{
    public static void main(String[] args) {
        animal a=new dog();
        a.sound();
    }
    
}