package com.example.it210_ss9_ex2;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
public class CodeFix {
    @GetMapping("/home")
    public String homePage(
            @CookieValue(value = "guest_name", required = false) String guestName,
            Model model) {
        if (guestName == null) {
            model.addAttribute("msg", "Chào khách lạ!");
        } else {
            model.addAttribute("msg", "Chào mừng " + guestName + " trở lại!");
        }
        return "home-page";
    }
}
// Không có cookie vẫn không ném ngoại lệ
// Tự đông gán giá trị null cho guestName nếu cookie không tồn tại