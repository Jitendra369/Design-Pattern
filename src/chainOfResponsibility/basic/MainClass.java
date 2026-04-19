package chainOfResponsibility.basic;

public class MainClass {

    public static void main(String[] args) {
        Handler handler1 = new LevelOneSupport();
        Handler handler2 = new LevelTwoSupportHandler();
        Handler handler3 = new LevelThreeHandler();

        handler1.setNextHandler(handler2);
        handler2.setNextHandler(handler3);

        handler1.handleRequest("three");
    }

}
