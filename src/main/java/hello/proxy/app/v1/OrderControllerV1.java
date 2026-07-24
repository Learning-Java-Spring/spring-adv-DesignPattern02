package hello.proxy.app.v1;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping //스프링은 @Controller 또는 @RequestMapping이 있어야 스프링 컨트롤러로 이식한다는것은 2.0까지만 맞는말이다.
//스프링 부트 3.0 (스프링프레임워크6.0)에서 @RestController 또느 @Controller를 붙여여 줘야 인식한다.
@ResponseBody
public interface OrderControllerV1 {

    @GetMapping("/v1/request")
    String request(@RequestParam("itemId") String itemId);

    @GetMapping("/v1/no-log")
    String noLog();

}
