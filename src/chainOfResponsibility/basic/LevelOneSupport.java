package chainOfResponsibility.basic;

public class LevelOneSupport implements Handler{

    private Handler nextHandler;

    @Override
    public void setNextHandler(Handler handler) {
        this.nextHandler = handler;
    }

    @Override
    public void handleRequest(String request) {
        if (request.equalsIgnoreCase("one")){
            System.out.println("request is handle by level1 operator");
        }else if (nextHandler != null){
            nextHandler.handleRequest(request);
        }
    }
}
