package hello.proxy.cglib;

import hello.proxy.cglib.code.TimeMethodInterceptor;
import hello.proxy.common.service.ConcreteService;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.cglib.proxy.Enhancer;


@Slf4j
public class CglibTest {

    @Test
    void cglib(){
        //인터페이스가 없는 일반클래스 동적 플록시 생성 과정
        ConcreteService target = new ConcreteService();

        // #1.Enhancer 객체 생성 (프록시 생성기)
        // - Enhancer는 CGBLIB에서 프록시 객체를 만들어내는 공장이다.
        Enhancer enhancer = new Enhancer();

        // #2.부모크래스 지정 (상속)
        //-CGBLIB는 인터페이스를 구현하는 대신, 실제 클래스를 상속(Inheritance)받아 가짜 자식 클래스(프록시)를 만든다.
        // ConcerteService.class를 상속받아.프록시를 만들겠다고 선언
        enhancer.setSuperclass(ConcreteService.class);

        // #3.Callback interceptor 지정
        // 프록시 객체의 메서드가 호출 되었을때, 그 호출을 가로채서 대신 실행할 로직(메니저)을 지정한다.
        enhancer.setCallback(new TimeMethodInterceptor(target));

        // #4.플록시 객체 생성
        //- 설정된 정보를 바탕으로 실제 프록시 객체를 메모리상에 생성합니다.
        ConcreteService proxy = (ConcreteService) enhancer.create();

        log.info("targetClass={}", target.getClass());
        log.info("proxyClass={}", proxy.getClass());
        proxy.call();
    }
}
