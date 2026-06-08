package ru.yandex.practicum.mymarket.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.yandex.practicum.mymarket.dto.ActionType;
import ru.yandex.practicum.mymarket.dto.ItemDto;
import ru.yandex.practicum.mymarket.dto.PageDto;
import ru.yandex.practicum.mymarket.dto.SortType;
import ru.yandex.practicum.mymarket.service.CartService;
import ru.yandex.practicum.mymarket.service.ItemService;

import java.util.List;

@Controller
public class ItemController {

    private final ItemService itemService;
    private final CartService cartService;

    public ItemController(ItemService itemService, CartService cartService) {
        this.itemService = itemService;
        this.cartService = cartService;
    }

    @GetMapping("/")
    public String index() {
        return "redirect:/items";
    }

    @GetMapping("/items")
    public String listItems(
            @RequestParam(defaultValue = "")    String search,
            @RequestParam(defaultValue = "NO")  SortType sort,
            @RequestParam(defaultValue = "1")   int pageNumber,
            @RequestParam(defaultValue = "5")   int pageSize,
            Model model) {

        List<List<ItemDto>> items = itemService.getItemsPage(search, sort, pageNumber, pageSize);
        PageDto paging = itemService.buildPageDto(search, sort, pageNumber, pageSize);

        model.addAttribute("items", items);
        model.addAttribute("search", search);
        model.addAttribute("sort", sort.name());
        model.addAttribute("paging", paging);
        return "items";
    }

    @PostMapping("/items")
    public String changeCartFromList(
            @RequestParam long id,
            @RequestParam ActionType action,
            @RequestParam(defaultValue = "")   String search,
            @RequestParam(defaultValue = "NO") SortType sort,
            @RequestParam(defaultValue = "1")  int pageNumber,
            @RequestParam(defaultValue = "5")  int pageSize) {

        cartService.changeCount(id, action);
        return "redirect:/items?search=" + search
                + "&sort=" + sort.name()
                + "&pageNumber=" + pageNumber
                + "&pageSize=" + pageSize;
    }

    @GetMapping("/items/{id}")
    public String itemDetail(@PathVariable long id, Model model) {
        model.addAttribute("item", itemService.getItem(id));
        return "item";
    }

    @PostMapping("/items/{id}")
    public String changeCartFromItem(
            @PathVariable long id,
            @RequestParam ActionType action,
            Model model) {

        cartService.changeCount(id, action);
        model.addAttribute("item", itemService.getItem(id));
        return "item";
    }
}
