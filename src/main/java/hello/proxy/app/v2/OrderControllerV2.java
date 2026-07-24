package hello.proxy.app.v2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@ResponseBody
public class OrderControllerV2 {

    private final OrderServiceV2 service;

    public OrderControllerV2(OrderServiceV2 service) {
        this.service = service;
    }

    @GetMapping("/v2/request")
    public String request(@RequestParam("itemId") String itemId){
        service.orderItem(itemId);
        return "OYes!!";
    }

    @GetMapping("/v2/no-log")
    public String noLog(){
        return "Okey@@";
    }
}
