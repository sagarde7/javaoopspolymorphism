class Animal {
    void eat(){
        System.out.println("animal eat");
    }
    
}
class Wolf extends Animal{
    @Override
    void eat(){
        System.out.println("wolf eat");
    }
}
public class Main {
    public static void main(String[] args) {
        Animal a=new Animal();
        a.eat();
        Animal w=new Wolf();
        w.eat();
        Wolf wf=new Wolf();
        wf.eat();
    }
    
}