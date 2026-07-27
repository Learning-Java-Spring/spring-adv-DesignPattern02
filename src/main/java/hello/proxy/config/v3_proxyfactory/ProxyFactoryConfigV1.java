package hello.proxy.config.v3_proxyfactory;


import hello.proxy.app.v1.*;
import hello.proxy.config.v3_proxyfactory.advice.LogTraceAdvice;
import hello.proxy.trace.logtrace.LogTrace;
import lombok.extern.slf4j.Slf4j;
import org.springframework.aop.Advisor;
import org.springframework.aop.framework.ProxyFactory;
import org.springframework.aop.support.DefaultPointcutAdvisor;
import org.springframework.aop.support.NameMatchMethodPointcut;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;


@Slf4j
@ConfigurationProperties
public class ProxyFactoryConfigV1 {

    @Bean
    public OrderControllerV1 orderControllerV1(LogTrace trace){
        OrderControllerV1 target = new OrderControllerV1Impl(orderService(trace));
        ProxyFactory proxyFactory = new ProxyFactory(target);
        proxyFactory.addAdvisor(getAdvisor(trace));
        OrderControllerV1 proxy = (OrderControllerV1Impl) proxyFactory.getProxy();
        log.info("ProxyFactory proxy={}, target={}", proxy.getClass(), target);

        return proxy;
    }


    @Bean
    public OrderServiceV1 orderService(LogTrace trace) {
        OrderServiceV1 target = new OrderServiceV1Impl(orderRepository(trace));
        ProxyFactory factory = new ProxyFactory(target);
        factory.addAdvisor(getAdvisor(trace));
        OrderServiceV1 proxy = (OrderServiceV1Impl) factory.getProxy();
        log.info("ProxyFactory proxy={}, target={}", proxy.getClass(), target);

        return proxy;
    }


    @Bean
    public OrderRepositoryV1 orderRepository(LogTrace trace) {
        OrderRepositoryV1 target = new OrderRepositoryV1Impl();
        ProxyFactory factory = new ProxyFactory(target);
        factory.addAdvisor(getAdvisor(trace));
        // interface <= impl
        OrderRepositoryV1 proxy = (OrderRepositoryV1Impl) factory.getProxy();
        log.info("ProxyFactory proxy={}, target={}", proxy.getClass(), target);

        return proxy;
    }

    private Advisor getAdvisor(LogTrace trace) {
        //pointcut
        NameMatchMethodPointcut pointcut = new NameMatchMethodPointcut();
        pointcut.setMappedNames("request*", "order*", "save*");

        //advice
        LogTraceAdvice advice = new LogTraceAdvice(trace);
        return new DefaultPointcutAdvisor(pointcut, advice);
    }



}
