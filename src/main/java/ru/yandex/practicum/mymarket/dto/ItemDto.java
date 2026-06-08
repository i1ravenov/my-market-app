package ru.yandex.practicum.mymarket.dto;

/**
 * DTO товара. id == -1 означает заглушку (пустая ячейка в сетке витрины).
 */
public record ItemDto(
        long id,
        String title,
        String description,
        String imgPath,
        long price,
        int count
) {
    /** Заглушка для выравнивания строки по 3 товара. */
    public static ItemDto placeholder() {
        return new ItemDto(-1, null, null, null, 0, 0);
    }
}
