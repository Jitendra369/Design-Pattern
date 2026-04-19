package ObserversDp.basic;

import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private List<Observer> observerList = new ArrayList<>();

    public void subscribe(Observer observer){
        observerList.add(observer);
    }

    public void unSubscribe(Observer observer){
        observerList.remove(observer);
    }

    public void notifyAllObserver(String message){
        for (Observer observer : observerList){
            observer.update(message);
        }
    }
}
