package com.example.demo_buoi6.controller;

import com.example.demo_buoi6.model.Product;
import com.example.demo_buoi6.service.CartService;
import com.example.demo_buoi6.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private ProductService productService;

    @GetMapping
    public String viewCart(Model model) {
        model.addAttribute("cartItems", cartService.getCartItems());
        model.addAttribute("totalPrice", cartService.getTotalPrice());
        return "cart/index";
    }

    @PostMapping("/add/{productId}")
    public String addToCart(@PathVariable("productId") int productId, @RequestParam("quantity") int quantity) {
        Product product = productService.getProductById(productId);
        if (product != null) {
            cartService.addToCart(product, quantity);
        }
        return "redirect:/cart";
    }

    @PostMapping("/update/{productId}")
    public String updateCart(@PathVariable("productId") Long productId, @RequestParam("quantity") int quantity) {
        cartService.updateCart(productId, quantity);
        return "redirect:/cart";
    }

    @GetMapping("/remove/{productId}")
    public String removeCartItem(@PathVariable("productId") Long productId) {
        cartService.removeCartItem(productId);
        return "redirect:/cart";
    }

    @GetMapping("/clear")
    public String clearCart() {
        cartService.clearCart();
        return "redirect:/cart";
    }
}
