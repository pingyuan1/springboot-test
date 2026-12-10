package com.demo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController // 告诉 Spring 这是一个接口控制器，返回 JSON 数据
public class HelloController {

    @GetMapping("/hello") // 映射 GET 请求路径
    public Map<String, Object> hello() {
        // 返回一个 Map，Spring Boot 会自动将其转换为 JSON 格式
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "Hello! Postman 调通啦！");
        result.put("data", "后端环境配置完美运行");
        System.out.println("测试一下。。。。。。。");
        return result;
    }
}