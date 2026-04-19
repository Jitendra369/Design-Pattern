package chainOfResponsibility.basic;

public class LevelThreeHandler implements Handler{

    private Handler nextHandler;

    @Override
    public void setNextHandler(Handler handler) {
        this.nextHandler = handler;
    }

    @Override
    public void handleRequest(String request) {
        if (request.equalsIgnoreCase("three")){
            System.out.println("request is handler at level 3");
        }else{
            System.out.println("request cannot be handle");
        }
    }
}
