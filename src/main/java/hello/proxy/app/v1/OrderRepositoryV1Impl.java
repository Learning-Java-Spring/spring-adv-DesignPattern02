package hello.proxy.app.v1;

import lombok.extern.slf4j.Slf4j;

import static java.lang.Thread.sleep;

@Slf4j
public class OrderRepositoryV1Impl implements OrderRepositoryV1 {
    @Override
    public void save(String itemId) {
        //저장로직
        if ("ex".equals(itemId)){
            throw new IllegalStateException("예외 발생 !!!!");
        }
        sleep(1000);
    }

    private void sleep(int millis) {
        try {
            Thread.sleep(millis);
            log.info("저장 완료");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
