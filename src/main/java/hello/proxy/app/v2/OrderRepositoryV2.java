package hello.proxy.app.v2;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class OrderRepositoryV2 {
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
