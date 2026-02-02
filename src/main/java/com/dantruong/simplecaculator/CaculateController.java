package com.dantruong.simplecaculator;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;

@Controller
public class CaculateController {

    private final CaculatorService caculatorService;

    public CaculateController(CaculatorService caculatorService) {
        this.caculatorService = caculatorService;
    }
    @GetMapping("/")
    public String showForm() {
        return "index";
    }
    @PostMapping("/caculate")
    public String processing(
            @RequestParam("num1") BigDecimal a,
            @RequestParam("num2") BigDecimal b,
            @RequestParam("symbol") String symbol,
            Model model) {

        String ketQua = caculatorService.caculate(symbol, a, b);
        model.addAttribute("num1", a);
        model.addAttribute("num2", b);
        model.addAttribute("result", ketQua);

        return "index";
    }
}