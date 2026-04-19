package chainOfResponsibility.basic;

public class LevelTwoSupportHandler implements Handler{

    private Handler nextHandler;

    @Override
    public void setNextHandler(Handler handler) {
        this.nextHandler = handler;
    }

    @Override
    public void handleRequest(String request) {
        if (request.equalsIgnoreCase("two")){
            System.out.println("request is handler at level 2");
        }else if (nextHandler != null){
            nextHandler.handleRequest(request);
        }
    }
}
