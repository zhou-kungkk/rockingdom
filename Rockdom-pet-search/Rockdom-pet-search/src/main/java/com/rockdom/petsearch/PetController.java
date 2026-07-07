package com.rockdom.petsearch;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller // 注意是 @Controller 不是 @RestController
public class PetController {

    @Autowired
    private PetService petService;

    // 打开首页
    @GetMapping("/")
    public String index() {
        return "index";
    }

    // 处理搜索请求
    @PostMapping("/search")
    public String search(@RequestParam Double height,
                         @RequestParam Double weight,
                         Model model) {
        List<Pet> pets = petService.searchPets(height, weight);

        if (pets.isEmpty()) {
            model.addAttribute("error", "没有找到匹配的宠物");
        } else {
            model.addAttribute("pets", pets);
        }
        return "result";
    }
}