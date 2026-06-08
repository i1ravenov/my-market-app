package ru.yandex.practicum.mymarket.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.yandex.practicum.mymarket.dto.ActionType;
import ru.yandex.practicum.mymarket.service.CartService;
import ru.yandex.practicum.mymarket.service.OrderService;

@Controller
public class CartController {

    private final CartService cartService;
    private final OrderService orderService;

    public CartController(CartService cartService, OrderService orderService) {
        this.cartService = cartService;
        this.orderService = orderService;
    }

    @GetMapping("/cart/items")
    public String cartPage(Model model) {
        model.addAttribute("items", cartService.getCartItems());
        model.addAttribute("total", cartService.getTotalSum());
        return "cart";
    }

    @PostMapping("/cart/items")
    public String changeCart(
            @RequestParam long id,
            @RequestParam ActionType action,
            Model model) {

        cartService.changeCount(id, action);
        model.addAttribute("items", cartService.getCartItems());
        model.addAttribute("total", cartService.getTotalSum());
        return "cart";
    }

    @PostMapping("/buy")
    public String buy() {
        long orderId = orderService.checkout();
        return "redirect:/orders/" + orderId + "?newOrder=true";
    }
}
