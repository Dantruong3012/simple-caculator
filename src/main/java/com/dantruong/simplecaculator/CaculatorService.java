package com.dantruong.simplecaculator;

import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.math.RoundingMode; // Nhớ import cái này

@Service
public class CaculatorService {
    public String caculate(String symbol, BigDecimal a, BigDecimal b){
        if (a == null || b == null) return "Vui lòng nhập số";
        if (symbol.equals("+")){
            return String.format("%.2f", a.add(b));
        } else if (symbol.equals("-")){
            return String.format("%.2f", a.subtract(b));
        } else if (symbol.equals("x")){
            return String.format("%.2f", a.multiply(b));
        } else if (symbol.equals("/")){
            if (b.compareTo(BigDecimal.ZERO) == 0) {
                return "Không thể chia cho 0";
            }
            return String.format("%.2f", a.divide(b, 2, RoundingMode.HALF_UP));
        }
        return "Phép tính không hợp lệ";
    }
}