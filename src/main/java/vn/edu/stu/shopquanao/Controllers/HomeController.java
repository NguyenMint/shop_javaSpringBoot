package vn.edu.stu.shopquanao.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @GetMapping({"/","/index.html"})
    public String home() {
        return "index";
    }
    @GetMapping({"/accounts.html"})
    public String accounts() {
        return "accounts";
    }
    @GetMapping({"/login.html"})
    public String login() {
        return "login";
    }
    @GetMapping({"/edit-product.html"})
    public String edit() {
        return "edit-product";
    }
    @GetMapping({"/edit-category.html"})
    public String editcategory() {
        return "edit-category";
    }
    @GetMapping({"/add-product.html"})
    public String add() {
        return "add-product";
    }
    @GetMapping({"/add-category.html"})
    public String addCate() {
        return "add-category";
    }
    @GetMapping({"/cart.html"})
    public String cart() {
        return "cart";
    }
    @GetMapping({"/cartDetails.html"})
    public String cartDetails() {
        return "cartDetails";
    }
}
