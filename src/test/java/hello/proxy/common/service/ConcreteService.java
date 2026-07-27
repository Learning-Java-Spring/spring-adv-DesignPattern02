package hello.proxy.common.service;

import lombok.extern.slf4j.Slf4j;
import lombok.extern.slf4j.XSlf4j;

@Slf4j
public class ConcreteService {

    public void call(){
        log.info("ConcreteService 호출 ");
    }
}
