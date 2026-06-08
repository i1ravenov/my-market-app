package ru.yandex.practicum.mymarket.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.yandex.practicum.mymarket.dto.ItemDto;
import ru.yandex.practicum.mymarket.dto.OrderDto;
import ru.yandex.practicum.mymarket.model.Order;
import ru.yandex.practicum.mymarket.model.OrderItem;
import ru.yandex.practicum.mymarket.repository.OrderRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartService cartService;

    public OrderService(OrderRepository orderRepository, CartService cartService) {
        this.orderRepository = orderRepository;
        this.cartService = cartService;
    }

    @Transactional
    public long checkout() {
        List<ItemDto> cartItems = cartService.getCartItems();
        if (cartItems.isEmpty()) {
            throw new IllegalStateException("Корзина пуста");
        }

        long total = cartItems.stream()
                .mapToLong(item -> item.price() * item.count())
                .sum();

        Order order = new Order();
        order.setTotalSum(total);

        for (ItemDto dto : cartItems) {
            OrderItem oi = new OrderItem();
            oi.setOrder(order);
            oi.setItemId(dto.id());
            oi.setTitle(dto.title());
            oi.setPrice(dto.price());
            oi.setCount(dto.count());
            order.getItems().add(oi);
        }

        Order saved = orderRepository.save(order);
        cartService.clearCart();
        return saved.getId();
    }

    @Transactional(readOnly = true)
    public List<OrderDto> getAllOrders() {
        return orderRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public OrderDto getOrder(long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Заказ не найден: " + id));
        return toDto(order);
    }

    // ── helpers ──────────────────────────────────────────────────────────────

    private OrderDto toDto(Order order) {
        List<ItemDto> items = order.getItems().stream()
                .map(oi -> new ItemDto(oi.getItemId(), oi.getTitle(), null, null, oi.getPrice(), oi.getCount()))
                .collect(Collectors.toList());
        return new OrderDto(order.getId(), items, order.getTotalSum());
    }
}
