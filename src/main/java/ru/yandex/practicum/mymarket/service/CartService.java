package ru.yandex.practicum.mymarket.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.yandex.practicum.mymarket.dto.ActionType;
import ru.yandex.practicum.mymarket.dto.ItemDto;
import ru.yandex.practicum.mymarket.model.CartItem;
import ru.yandex.practicum.mymarket.model.Item;
import ru.yandex.practicum.mymarket.repository.CartItemRepository;
import ru.yandex.practicum.mymarket.repository.ItemRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CartService {

    private final CartItemRepository cartItemRepository;
    private final ItemRepository itemRepository;

    public CartService(CartItemRepository cartItemRepository, ItemRepository itemRepository) {
        this.cartItemRepository = cartItemRepository;
        this.itemRepository = itemRepository;
    }

    @Transactional
    public void changeCount(long itemId, ActionType action) {
        Optional<CartItem> opt = cartItemRepository.findById(itemId);

        switch (action) {
            case PLUS -> {
                if (opt.isPresent()) {
                    opt.get().setCount(opt.get().getCount() + 1);
                } else {
                    cartItemRepository.save(new CartItem(itemId, 1));
                }
            }
            case MINUS -> {
                if (opt.isPresent()) {
                    int newCount = opt.get().getCount() - 1;
                    if (newCount <= 0) {
                        cartItemRepository.deleteById(itemId);
                    } else {
                        opt.get().setCount(newCount);
                    }
                }
            }
            case DELETE -> cartItemRepository.deleteById(itemId);
        }
    }

    @Transactional(readOnly = true)
    public List<ItemDto> getCartItems() {
        List<CartItem> cartItems = cartItemRepository.findAll().stream()
                .filter(ci -> ci.getCount() > 0)
                .collect(Collectors.toList());

        return cartItems.stream()
                .map(ci -> {
                    Item item = itemRepository.findById(ci.getItemId())
                            .orElseThrow(() -> new IllegalArgumentException("Товар не найден: " + ci.getItemId()));
                    return new ItemDto(item.getId(), item.getTitle(), item.getDescription(),
                            item.getImgPath(), item.getPrice(), ci.getCount());
                })
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public long getTotalSum() {
        return getCartItems().stream()
                .mapToLong(item -> item.price() * item.count())
                .sum();
    }

    @Transactional
    public void clearCart() {
        cartItemRepository.deleteAll();
    }
}
