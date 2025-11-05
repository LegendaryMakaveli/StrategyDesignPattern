public class ModelDuck extends Duck{

    public ModelDuck(){
        flyBehavior = new FlyNoWay();
        quackBehavior = new Qauck();
    }
    public void display() {
        System.out.println("I'm a ModelDuck");
    }
}
