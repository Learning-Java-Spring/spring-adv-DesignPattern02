package hello.proxy.app.v3;

import hello.proxy.trace.TraceStatus;
import hello.proxy.trace.logtrace.LogTrace;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderServiceV3 {
    private final OrderRepositoryV3 repository;
    private final LogTrace trace;


    public void orderItem(String itemId){
        repository.save(itemId);
    }


}
