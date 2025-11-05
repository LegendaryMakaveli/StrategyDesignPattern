public class MiniDuckSimulator {
    static void main(String[] args) {
        Duck mallard = new MallardDuck();
        mallard.performQuack();
        mallard.performFly();


        Duck model = new  ModelDuck();
        model.performFly();
        model.setFlyBehavior(new FlyingWithRocket());
        model.performFly();
    }
}
