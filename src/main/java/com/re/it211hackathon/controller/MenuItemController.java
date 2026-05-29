package com.re.it211hackathon.controller;

import com.re.it211hackathon.model.dto.MenuItemRequest;
import com.re.it211hackathon.model.dto.MenuItemResponse;
import com.re.it211hackathon.service.MenuItemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/menu-items")
@RequiredArgsConstructor
public class MenuItemController {

    private final MenuItemService menuItemService;

    @PostMapping
    public ResponseEntity<MenuItemResponse> create(@Valid @RequestBody MenuItemRequest request) {
        return new ResponseEntity<>(menuItemService.create(request), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<MenuItemResponse>> getAll(
            @RequestParam(value = "keyword", required = false) String keyword,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(menuItemService.getAll(keyword, pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MenuItemResponse> updatePut(
            @PathVariable Long id,
            @Valid @RequestBody MenuItemRequest request) {
        return ResponseEntity.ok(menuItemService.updatePut(id, request));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<MenuItemResponse> updatePatch(
            @PathVariable Long id,
            @RequestBody MenuItemRequest request) {
        return ResponseEntity.ok(menuItemService.updatePatch(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        menuItemService.delete(id);
        return ResponseEntity.ok("Xóa thông tin sản phẩm thành công.");
    }
}
