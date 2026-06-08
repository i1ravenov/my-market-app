package ru.yandex.practicum.mymarket.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import ru.yandex.practicum.mymarket.dto.ItemDto;
import ru.yandex.practicum.mymarket.dto.PageDto;
import ru.yandex.practicum.mymarket.dto.SortType;
import ru.yandex.practicum.mymarket.model.CartItem;
import ru.yandex.practicum.mymarket.model.Item;
import ru.yandex.practicum.mymarket.repository.CartItemRepository;
import ru.yandex.practicum.mymarket.repository.ItemRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ItemService {

    private final ItemRepository itemRepository;
    private final CartItemRepository cartItemRepository;

    public ItemService(ItemRepository itemRepository, CartItemRepository cartItemRepository) {
        this.itemRepository = itemRepository;
        this.cartItemRepository = cartItemRepository;
    }

    public List<List<ItemDto>> getItemsPage(String search, SortType sort, int pageNumber, int pageSize) {
        Pageable pageable = PageRequest.of(pageNumber - 1, pageSize, toSort(sort));
        Page<Item> page = (search == null || search.isBlank())
                ? itemRepository.findAll(pageable)
                : itemRepository.findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(search, search, pageable);

        Map<Long, Integer> cartCounts = cartCountMap();
        List<ItemDto> flat = page.getContent().stream()
                .map(item -> toDto(item, cartCounts))
                .collect(Collectors.toList());

        return splitIntoRows(flat, 3);
    }

    public PageDto buildPageDto(String search, SortType sort, int pageNumber, int pageSize) {
        Pageable pageable = PageRequest.of(pageNumber - 1, pageSize, toSort(sort));
        Page<Item> page = (search == null || search.isBlank())
                ? itemRepository.findAll(pageable)
                : itemRepository.findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(search, search, pageable);

        return new PageDto(pageSize, pageNumber, page.hasPrevious(), page.hasNext());
    }

    public ItemDto getItem(long id) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Товар не найден: " + id));
        Map<Long, Integer> cartCounts = cartCountMap();
        return toDto(item, cartCounts);
    }

    // ── helpers ──────────────────────────────────────────────────────────────

    private Map<Long, Integer> cartCountMap() {
        return cartItemRepository.findAll().stream()
                .collect(Collectors.toMap(CartItem::getItemId, CartItem::getCount));
    }

    private ItemDto toDto(Item item, Map<Long, Integer> cartCounts) {
        int count = cartCounts.getOrDefault(item.getId(), 0);
        return new ItemDto(item.getId(), item.getTitle(), item.getDescription(),
                item.getImgPath(), item.getPrice(), count);
    }

    private Sort toSort(SortType sort) {
        if (sort == null) return Sort.unsorted();
        return switch (sort) {
            case ALPHA -> Sort.by("title");
            case PRICE -> Sort.by("price");
            default    -> Sort.unsorted();
        };
    }

    private List<List<ItemDto>> splitIntoRows(List<ItemDto> flat, int cols) {
        List<List<ItemDto>> rows = new ArrayList<>();
        int i = 0;
        while (i < flat.size()) {
            List<ItemDto> row = new ArrayList<>();
            for (int c = 0; c < cols; c++) {
                row.add(i < flat.size() ? flat.get(i++) : ItemDto.placeholder());
            }
            rows.add(row);
        }
        return rows;
    }
}
