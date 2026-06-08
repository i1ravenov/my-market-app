package ru.yandex.practicum.mymarket.controller;

import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.io.IOException;

@Controller
public class ImageController {

    /**
     * Отдаёт файл изображения из classpath:/static/images/{filename}.
     * Spring Boot и так отдаёт статику из /static, но этот контроллер
     * нужен для пути /images/{filename}, совпадающего с imgPath в БД.
     */
    @GetMapping("/images/{filename:.+}")
    public ResponseEntity<Resource> getImage(@PathVariable String filename) throws IOException {
        Resource resource = new ClassPathResource("static/images/" + filename);
        if (!resource.exists()) {
            return ResponseEntity.notFound().build();
        }
        // Определяем Content-Type по расширению (SVG, JPG, PNG, ...)
        String contentType = filename.endsWith(".svg") ? "image/svg+xml" : MediaType.IMAGE_JPEG_VALUE;
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(contentType))
                .body(resource);
    }
}
