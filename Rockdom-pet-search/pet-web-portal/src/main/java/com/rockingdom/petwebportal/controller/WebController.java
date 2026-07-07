package com.rockingdom.petwebportal.controller;   // 改成你自己的包名

import com.rockingdom.petwebportal.dto.PetDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@Controller
public class WebController {

    @Autowired
    private RestTemplate restTemplate;

    // 这里指向我们刚启动的 API 服务地址
    private final String API_BASE_URL = "http://localhost:8082/api/pets";

    // 显示首页（查询表单）
    @GetMapping("/")
    public String index() {
        return "index";
    }

    // 处理查询请求，调用 API 并返回结果页
    @PostMapping("/search")
    public String search(@RequestParam Double height,
                         @RequestParam Double weight,
                         Model model) {
        // 构建带参数的完整 URL
        String url = UriComponentsBuilder.fromUri(URI.create(API_BASE_URL))
                .queryParam("height", height)
                .queryParam("weight", weight)
                .toUriString();

        // 调用 API 服务，获取 JSON 并自动转换成 List<PetDTO>
        List<PetDTO> pets = restTemplate.exchange(
                url,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<PetDTO>>() {}
        ).getBody();

        // 把数据放进 Model，供 result.html 使用
        model.addAttribute("pets", pets);
        return "result";
    }
}