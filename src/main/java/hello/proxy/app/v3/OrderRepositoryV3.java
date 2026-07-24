package hello.proxy.app.v3;

import org.springframework.stereotype.Repository;

import static java.lang.Thread.sleep;

@Repository
public class OrderRepositoryV3 {

    public void save(String itemId){
        //저장로직
        if ("ex".equals(itemId)) {
            throw new IllegalStateException("예외발생!!!!");
        }
        sleep(1000);
    }

    private void sleep(long millis){
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
