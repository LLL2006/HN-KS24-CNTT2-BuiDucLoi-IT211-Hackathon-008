package com.re.it211hackathon.service.impl;

import com.re.it211hackathon.exception.ResourceNotFoundException;
import com.re.it211hackathon.model.dto.MenuItemRequest;
import com.re.it211hackathon.model.dto.MenuItemResponse;
import com.re.it211hackathon.model.entity.MenuItem;
import com.re.it211hackathon.repository.MenuItemRepository;
import com.re.it211hackathon.service.MenuItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MenuItemServiceImpl implements MenuItemService {
    private final MenuItemRepository menuItemRepository;

    @Override
    @Transactional
    public MenuItemResponse create(MenuItemRequest request) {
        MenuItem menuItem = MenuItem.builder()
                .name(request.getName())
                .category(request.getCategory())
                .price(request.getPrice())
                .status(request.getStatus())
                .isDeleted(false)
                .build();

        MenuItem saved = menuItemRepository.save(menuItem);
        return mapToResponse(saved);
    }

    @Override
    public Page<MenuItemResponse> getAll(String keyword, Pageable pageable) {
        return menuItemRepository.findByKeyword(keyword, pageable).map(this::mapToResponse);
    }

    @Override
    public MenuItemResponse updatePut(Long id, MenuItemRequest request) {
        MenuItem menuItem = menuItemRepository.findActiveById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm với ID: " + id));

        menuItem.setName(request.getName());
        menuItem.setCategory(request.getCategory());
        menuItem.setPrice(request.getPrice());
        menuItem.setStatus(request.getStatus());

        return mapToResponse(menuItemRepository.save(menuItem));
    }

    @Override
    public MenuItemResponse updatePatch(Long id, MenuItemRequest request) {
        MenuItem menuItem = menuItemRepository.findActiveById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm với ID: " + id));

        if (request.getName() != null && !request.getName().isBlank()) {
            menuItem.setName(request.getName());
        }
        if (request.getCategory() != null && !request.getCategory().isBlank()) {
            menuItem.setCategory(request.getCategory());
        }
        if (request.getPrice() != null) {
            if (request.getPrice() <= 0) throw new IllegalArgumentException("Giá bán phải lớn hơn 0");
            menuItem.setPrice(request.getPrice());
        }
        if (request.getStatus() != null) {
            menuItem.setStatus(request.getStatus());
        }

        return mapToResponse(menuItemRepository.save(menuItem));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        MenuItem menuItem = menuItemRepository.findActiveById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm với ID: " + id));

        menuItem.setIsDeleted(true);
        menuItemRepository.save(menuItem);
    }

    private MenuItemResponse mapToResponse(MenuItem menuItem) {
        MenuItemResponse response = new MenuItemResponse();
        response.setId(menuItem.getId());
        response.setName(menuItem.getName());
        response.setCategory(menuItem.getCategory());
        response.setPrice(menuItem.getPrice());
        response.setStatus(menuItem.getStatus());
        return response;
    }
}
