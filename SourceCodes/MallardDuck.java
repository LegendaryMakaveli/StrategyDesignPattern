public class MallardDuck extends Duck{
    public MallardDuck(){
        flyBehavior = new FlyingWithWIng();
        quackBehavior = new Qauck();
    }
    public void display() {
        System.out.println("This is the subclass MallardDuck");
    }
}
